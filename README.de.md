[🇬🇧 English](README.md) · 🇩🇪 Deutsch

# java-learning

Mein Java-Lernpfad in einem Repo: von den ersten Konsolenprogrammen über selbstgebaute Datenstrukturen und einen Kampfsimulator bis zu getesteten Maven-Übungen. Archiviert, als Dokument dafür, wie ich gelernt habe.

> Status: archiviert. Die ursprünglichen Einzelrepos wurden hier mit ihrer Commit-Historie zusammengeführt.

## Wo anfangen

Wenn du nur fünf Minuten hast, schau dir diese zwei an:

1. **[custom-datastructures](custom-datastructures/)** – generische doppelt verkettete Liste und eine Queue darauf, ohne `java.util`, mit JUnit-5-Tests.
2. **[rpn-calculator](rpn-calculator/RPNRechner/)** – interaktiver RPN-Rechner mit eigenem Stack und eigener Liste (dynamische `double`-Arrays), mit Fehlerbehandlung, die den Stack bei Fehlern unverändert lässt.

Als größeres Programm danach: **[pkemn](pkemn/)**, ein rundenbasierter Pokémon-Kampfsimulator mit drei Schichten (UI, Logik, Daten).

## Die vier Zeilen

- **Warum:** Ich wollte verstehen, was Java-Collections darunter tun, statt sie nur aufzurufen, und OOP an Programmen üben, die größer sind als eine Datei.
- **Was ich gebaut habe:** Sieben Ordner in der Reihenfolge ihres Wachstums: rohe erste Schritte, kleine Spiele, selbstgebaute Liste/Stack/Queue, ein RPN-Rechner, eine Personenverwaltung mit eigenen Exceptions und Streams, ein Kampfsimulator und Maven-Übungen mit JUnit.
- **Der schwierigste Teil:** Die Datenstrukturen an den Rändern richtig zu bekommen. In `MyDoubleLinkedList` lief `tail()` zuerst vom Kopf durch die Liste, statt den Tail-Zeiger zurückzugeben (behoben, im Code kommentiert). Im RPN-Rechner wurden negative Zahlen zuerst als unbekannte Operatoren gelesen, und Division durch null zerstörte den Stack; beides ist behoben, der Stack bleibt bei Fehlern unverändert.
- **Als Nächstes:** Hier nicht fortgeführt. Die späteren Arbeiten bauen auf diesen Grundlagen auf: [YourBrand.Java](https://github.com/Saos-EBB/YourBrand.Java), [JoB.BoT](https://github.com/Saos-EBB/JoB.BoT), [ARTEXLight](https://github.com/Saos-EBB/ARTEXLight).

Mit Claude Code als Helfer gebaut. Ich entscheide, prüfe und teste.

## Projekte

| Ordner | Was es ist |
|---|---|
| [first-steps-in-java](first-steps-in-java/README.md) | Rohes Archiv der allerersten Konsolenprogramme (Spiele, Sortieren, Chiffren, ANSI-Spielereien). Bewusst unaufgeräumt. |
| [games](games/README.md) | Game of Life, MasterMind, Minesweeper V2 im Terminal. |
| [custom-datastructures](custom-datastructures/README.md) | Generische doppelt verkettete Liste, Queue, JUnit-5-Tests. |
| [rpn-calculator](rpn-calculator/RPNRechner/README.md) | RPN-Rechner mit eigenem `MyStack` und `MyList`. |
| [personal-management](personal-management/README.md) | Personenverwaltung mit eigenen Exceptions, Regex-Namensprüfung, Streams. |
| [pkemn](pkemn/README.md) | Rundenbasierter Kampfsimulator, Daten aus CSV, Statuseffekte. |
| [ausbildung-uebungen](ausbildung-uebungen/README.md) | Maven-Übungen aus der Ausbildung: PM, Shapes (Vererbung), LinkedLists, mit Tests. |

Hinweis: Manche Programme kommen mehrfach vor (zum Beispiel die Spiele oder `MyStack`). Das ist Absicht; die späteren Versionen sind aufgeräumte Neuschreibungen der Originale aus `first-steps-in-java`.

## Features

- Verkettete Liste und Queue mit Generics und Indexprüfung (`IndexOutOfBoundsException`)
- Stack und Liste als dynamische Arrays, keine `java.util`-Collections
- RPN-Operatoren: `+ - * /`, `sqrt`, `inv`, `fact`, `ln`, `yx`, `dup`, `swap`, `drop`, `pi`, `clear`
- Kampfsimulator mit Verbrennung, Gift, Einfrieren, Paralyse, Schlaf, Verwirrung, Flinch und getrennter Schadensformel für physisch/speziell. Typeneffektivität wird geladen, aber noch nicht genutzt (im README dort dokumentiert).
- Eigene Exceptions und JUnit-5-Tests in Personenverwaltung und Maven-Projekt

## Tech-Stack

Java (21 oder neuer laut Unter-READMEs), JUnit 5, Maven für `ausbildung-uebungen`. Keine weiteren Abhängigkeiten.

## Schnellstart

Die meisten Programme sind einfache `.java`-Dateien ohne Build-Tool. Befehle wie in den Unter-READMEs:

```bash
# Datenstruktur-Demo
cd custom-datastructures/datastructures
javac Main.java MyDoubleLinkedList.java MyQueue.java Node.java && java Main

# RPN-Rechner
cd rpn-calculator/RPNRechner
javac *.java && java TaschenRechnerV42Adv

# Maven-Übungen mit Tests
cd ausbildung-uebungen
mvn test
```

`pkemn` braucht die Datendateien relativ zum Arbeitsverzeichnis, siehe dessen [README](pkemn/README.md).

## Hinweise

- Kommentare im Code und einige Ordner-READMEs sind auf Deutsch, weil ich in einer deutschsprachigen Ausbildung gelernt habe.
- `pkemn` enthält Pokémon-Namen und -Werte als Klartext-Lerndaten, von mir selbst aus den offiziellen Spielwerten zusammengestellt. Diese gehören nicht mir und fallen nicht unter die Code-Lizenz. Es ist ein nichtkommerzielles Fanprojekt ohne Verbindung zu Nintendo, Game Freak, Creatures oder The Pokémon Company.
- Da das Repo archiviert ist, ist es schreibgeschützt.

## Lizenz

MIT, siehe [LICENSE](LICENSE). Einige Ordner enthalten eine eigene Kopie derselben MIT-Lizenz.
