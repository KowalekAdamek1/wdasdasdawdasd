package pl.zenith.client;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;

public final class ModuleManager {
    private final List<Module> modules = new ArrayList<>();
    public void add(Module m) { modules.add(m); }
    public List<Module> all() { return List.copyOf(modules); }
    public List<Module> in(Module.Category c) { return modules.stream().filter(m -> m.category() == c).toList(); }
    public void tick(MinecraftClient client) {
        // Moduły aktywne wykonują tu logikę po stronie klienta.
    }
    public void registerDefaults() {
        add(new Module("Auto Clicker", "Automatyczne klikanie — konfiguracja do dodania", Module.Category.COMBAT));
        add(new Module("Aim Assist", "Asysta celowania — konfiguracja do dodania", Module.Category.COMBAT));
        add(new Module("Reach Display", "Podgląd zasięgu interakcji", Module.Category.COMBAT));
        add(new Module("Hit Sounds", "Dźwięk przy trafieniu — konfiguracja do dodania", Module.Category.COMBAT));
        add(new Module("Target HUD", "Panel informacji o celu — konfiguracja do dodania", Module.Category.COMBAT));
        add(new Module("Toggle Sprint", "Przełączany sprint", Module.Category.MOVEMENT));
        add(new Module("Fullbright", "Rozjaśnienie obrazu — konfiguracja do dodania", Module.Category.RENDER));
        add(new Module("ESP", "Podświetlanie encji — konfiguracja do dodania", Module.Category.RENDER));
        add(new Module("Tracers", "Linie do encji — konfiguracja do dodania", Module.Category.RENDER));
        add(new Module("Keystrokes", "Wyświetlanie klawiszy — konfiguracja do dodania", Module.Category.MISC));
        add(new Module("FPS Counter", "Licznik FPS", Module.Category.MISC));
    }
}
