package com.example.lab5chat.ui.message

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.lab5chat.data.database.ChatDatabase
import com.example.lab5chat.data.entity.Message
import com.example.lab5chat.databinding.FragmentMessageBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MessageFragment : Fragment() {

    private var _binding: FragmentMessageBinding? = null
    private val binding get() = _binding!!

    private var selectedPhotoUri: Uri? = null

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            selectedPhotoUri = it
            binding.photoPreview.setImageURI(it)
            binding.photoPreview.visibility = View.VISIBLE
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMessageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.closeButton.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.addPhotoButton.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.sendButton.setOnClickListener {
            sendMessage()
        }

        setupInputListeners()
    }

    private fun setupInputListeners() {
        binding.nameEditText.addTextChangedListener {
            updateSendButtonState()
        }

        binding.messageEditText.addTextChangedListener {
            updateSendButtonState()
        }
    }

    private fun updateSendButtonState() {
        val name = binding.nameEditText.text.toString().trim()
        val message = binding.messageEditText.text.toString().trim()
        binding.sendButton.isEnabled = name.isNotEmpty() && message.isNotEmpty()
    }

    private fun sendMessage() {
        val name = binding.nameEditText.text.toString().trim()
        val messageText = binding.messageEditText.text.toString().trim()
        val photoUri = selectedPhotoUri?.toString()

        val message = Message(
            authorName = name,
            text = messageText,
            photoUri = photoUri
        )

        CoroutineScope(Dispatchers.IO).launch {
            ChatDatabase.getDatabase(requireContext()).messageDao().insert(message)
            launch(Dispatchers.Main) {
                findNavController().navigateUp()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
