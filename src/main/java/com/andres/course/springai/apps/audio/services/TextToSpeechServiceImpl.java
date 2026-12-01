package com.andres.course.springai.apps.audio.services;

import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.audio.tts.TextToSpeechPrompt;
import org.springframework.stereotype.Service;

@Service
public class TextToSpeechServiceImpl implements TextToSpeechService {

    private final TextToSpeechModel model;
    public TextToSpeechServiceImpl(TextToSpeechModel model) {
        this.model = model;
    }
    @Override
    public byte[] createNarration(String text) {
        byte[] audio = model.call(new TextToSpeechPrompt(text))
                .getResult()
                .getOutput();
        System.out.println(">>> Bytes de audio recibidos: " + (audio == null ? "null" : audio.length));
        return audio;
    }
}
