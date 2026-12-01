package com.andres.course.springai.apps.audio.services;

public interface TextToSpeechService {
    byte[] createNarration(String text);
}
