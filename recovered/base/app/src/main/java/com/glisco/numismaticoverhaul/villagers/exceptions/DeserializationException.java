package com.glisco.numismaticoverhaul.villagers.exceptions;

/* JADX INFO: loaded from: base.apk:mchost-compat/stacc-153-original-field-annotation.jar:com/glisco/numismaticoverhaul/villagers/exceptions/DeserializationException.class */
public class DeserializationException extends RuntimeException {
    private final DeserializationContext context;

    public DeserializationException(String message) {
        super(message);
        this.context = DeserializationContext.getCurrentState();
    }

    public DeserializationContext getContext() {
        return this.context;
    }
}
