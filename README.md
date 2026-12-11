# Livets spill (GUI)

Conways Game of Life i Java med grafisk grensesnitt i Swing, bygget etter MVC-mønsteret (Model-View-Controller). Det finnes også en [terminalversjon](https://github.com/robertegelund/livets_spill-terminalvisning).

## Funksjoner

- Rutenett med tilfeldig startoppsett (omtrent en tredjedel av cellene starter levende).
- Klikk på en celle for å gjøre den levende (`O`) eller død (`.`).
- **Start** kjører en ny generasjon hvert andre sekund. Trykk **Start** igjen for å pause.
- Viser antall levende celler og generasjonsnummer.
- **Avslutt** lukker programmet.

Alle celler oppdateres samtidig for hver generasjon, slik reglene i Game of Life krever. Kanten av brettet regnes som død (brettet «går ikke rundt»).

## Teknologi

- Java med Swing/AWT fra standardbiblioteket
- Ingen byggeverktøy eller eksterne avhengigheter

## Kjøre programmet

Krever en JDK og et skrivebordsmiljø (Swing trenger skjerm).

```bash
javac -d out *.java
java -cp out Hovedprogram          # 10 x 10 rutenett
java -cp out Hovedprogram 20 30    # 20 rader x 30 kolonner
```

Oppgir du størrelse, må begge tallene være positive heltall. Ellers skrives en bruksmelding ut.

## Struktur

| Fil | Rolle |
|---|---|
| `Hovedprogram.java` | Startpunkt, leser rutenettstørrelsen og starter GUI-et på Swing-tråden |
| `ModelGoL.java` | Modell: rutenettet av celler og naboskap |
| `Celle.java` | En celle med status, naboer og overlevelsesregler |
| `ViewGoL.java` | Swing-vinduet, knappene og statuslinjen |
| `ControllerGoL.java` | Kobler modell og visning, og kjører generasjonene i en egen tråd |
