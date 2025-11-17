package com.santorini.God;

public class GodCardFactory {

    public static GodCard createGodCard(String name) {
        if (name == null || name.isEmpty()) {
            return new NoGodCard();
        }
        switch (name.toLowerCase()) {
            case "demeter":
                return new Demeter();
            case "hephaestus":
                return new Hephaestus();
            case "minotaur":
                return new Minotaur();
            case "pan":
                return new Pan();
            default:
                return new NoGodCard();
        }
    }
}