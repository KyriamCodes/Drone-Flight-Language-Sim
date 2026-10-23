package no.uio.aeroscript;

import java.util.HashMap;
import java.util.function.Consumer;


//might scrap this tbh dont know if we need listeners
public class ListenerHolder {
    private final HashMap<String, Consumer<String>> listeners;

    public ListenerHolder(HashMap<String, Consumer<String>> listeners){
        this.listeners = listeners;
        setupListeners();
    }

    public void setupListeners(){

    }


}
