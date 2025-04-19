package com.example.travelapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.travelapp.R;
import com.example.travelapp.adapters.ChatMessageAdapter;
import com.example.travelapp.adapters.ChatSuggestionAdapter;
import com.example.travelapp.models.ChatMessage;
import com.example.travelapp.utils.ChatbotHelper;

import java.util.ArrayList;
import java.util.List;

public class ChatbotFragment extends Fragment {

    private RecyclerView rvMessages;
    private RecyclerView rvSuggestions;
    private EditText etMessage;
    private ImageButton btnSend;
    private LinearLayout llWelcomeState;
    private ImageView ivBack;
    private ChatMessageAdapter messageAdapter;
    private ChatSuggestionAdapter suggestionAdapter;
    private List<ChatMessage> messageList;
    private List<String> suggestionList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chatbot, container, false);

        // Initialize views
        rvMessages = view.findViewById(R.id.rvMessages);
        rvSuggestions = view.findViewById(R.id.rvSuggestions);
        etMessage = view.findViewById(R.id.etMessage);
        btnSend = view.findViewById(R.id.btnSend);
        llWelcomeState = view.findViewById(R.id.llWelcomeState);
        ivBack = view.findViewById(R.id.ivBack);

        // Set up messages RecyclerView
        messageList = new ArrayList<>();
        messageAdapter = new ChatMessageAdapter(requireContext(), messageList);
        rvMessages.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvMessages.setAdapter(messageAdapter);

        // Set up suggestions RecyclerView
        suggestionList = new ArrayList<>();
        suggestionAdapter = new ChatSuggestionAdapter(requireContext(), suggestionList);
        rvSuggestions.setLayoutManager(new LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false));
        rvSuggestions.setAdapter(suggestionAdapter);

        // Set up suggestion click listener
        suggestionAdapter.setOnSuggestionClickListener(new ChatSuggestionAdapter.OnSuggestionClickListener() {
            @Override
            public void onSuggestionClick(String suggestion, int position) {
                sendMessage(suggestion);
            }
        });

        // Set up click listeners
        setupClickListeners();

        // Show welcome message if it's the first time
        if (messageList.isEmpty()) {
            showWelcomeMessage();
        }

        return view;
    }

    private void setupClickListeners() {
        // Send message button
        btnSend.setOnClickListener(v -> {
            String message = etMessage.getText().toString().trim();
            if (!message.isEmpty()) {
                sendMessage(message);
                etMessage.setText("");
            }
        });

        // Back button
        ivBack.setOnClickListener(v -> {
            // Go back to previous fragment
            requireActivity().getSupportFragmentManager().popBackStack();
        });
    }

    private void showWelcomeMessage() {
        // Show welcome state
        llWelcomeState.setVisibility(View.VISIBLE);

        // Add welcome message from bot
        ChatMessage welcomeMessage = new ChatMessage(
                "Bonjour, je suis votre assistant de voyage ! Comment puis-je vous aider aujourd'hui ?",
                System.currentTimeMillis(),
                false
        );
        messageList.add(welcomeMessage);
        messageAdapter.notifyItemInserted(messageList.size() - 1);
        scrollToBottom();

        // Set initial suggestions in the horizontal RecyclerView
        updateSuggestions("bonjour");
    }

    private void sendMessage(String message) {
        // Hide welcome state if visible
        if (llWelcomeState.getVisibility() == View.VISIBLE) {
            llWelcomeState.setVisibility(View.GONE);
        }

        // Add user message to list
        ChatMessage userMessage = new ChatMessage(
                message,
                System.currentTimeMillis(),
                true
        );
        messageList.add(userMessage);
        messageAdapter.notifyItemInserted(messageList.size() - 1);
        scrollToBottom();

        // Get bot response
        getBotResponse(message);
    }

    private void getBotResponse(String userMessage) {
        // Simulate typing delay
        rvMessages.postDelayed(() -> {
            // Get response from chatbot helper
            String botResponse = ChatbotHelper.generateResponse(userMessage);
            
            // Add bot message to list
            ChatMessage botMessage = new ChatMessage(
                    botResponse,
                    System.currentTimeMillis(),
                    false
            );
            messageList.add(botMessage);
            messageAdapter.notifyItemInserted(messageList.size() - 1);
            scrollToBottom();

            // Update suggestions based on user message
            updateSuggestions(userMessage);
        }, 1000); // 1 second delay to simulate typing
    }

    private void updateSuggestions(String userMessage) {
        // Get new suggestions based on the user message
        List<String> newSuggestions = ChatbotHelper.generateSuggestions(userMessage);
        
        // Update the suggestion list
        suggestionList.clear();
        suggestionList.addAll(newSuggestions);
        suggestionAdapter.notifyDataSetChanged();
    }

    private void scrollToBottom() {
        if (messageAdapter.getItemCount() > 0) {
            rvMessages.smoothScrollToPosition(messageAdapter.getItemCount() - 1);
        }
    }
}
