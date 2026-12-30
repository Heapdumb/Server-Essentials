# Heapdumb Plugin-Template

Das Grundgerüst für neue Paper-Plugins.

## Neues Plugin anfangen

1. Oben auf GitHub **Use this template → Create a new repository** klicken und den Namen vom Plugin eintragen.
2. Das neue Repository klonen und in dem Ordner das Setup starten, braucht Java 21 oder neuer:

   ```bash
   java Setup.java
   ```

   Es fragt nach Name und Beschreibung und trägt beides überall ein: Paket, Hauptklasse, `pom.xml`, `plugin.yml` und den Titel im Chat. Danach löscht es sich selbst.
3. In IntelliJ öffnen, mit `mvn` bauen, committen.

## Was drin ist

| Ordner | Inhalt |
|---|---|
| `bootstrap` | `ServerInitializer` startet alles, `CommandRegistry` meldet Befehle an |
| `dependency` | `ServerContext` erstellt alle Services, jeden nur einmal |
| `core` | `BaseCommand`, `ItemBuilder`, `TextUtil`, `Messages`, `Log` |
| `language` | `LanguageService`, Texte auf Deutsch und Englisch |

## Neuer Befehl

1. Klasse von `BaseCommand` ableiten, Texte über `languageService.send(player, "schlüssel")` schicken.
2. In `CommandRegistry.register()` anmelden.
3. In der `plugin.yml` unter `commands` eintragen, sonst startet das Plugin nicht. Das Beispiel dort ist auskommentiert.
4. Neue Texte in `messages_en.yml` **und** `messages_de.yml` eintragen.
