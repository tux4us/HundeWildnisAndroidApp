<div align="center">

# 🐕 HundeWildnis App

**Mobiler Begleiter für professionelles Hundetraining, Wildnispädagogik und den Alltag mit dem Hund**

[![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](https://www.android.com/)
[![Kotlin](https://img.shields.io/badge/Kotlin-100%25-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Version](https://img.shields.io/badge/Version-27.92%20Build%20148-C9A84C?style=flat-square)](#)
[![License](https://img.shields.io/badge/Lizenz-GPL--3.0--or--later-5C8A3C?style=flat-square)](LICENSE)
[![No Google Services](https://img.shields.io/badge/Google%20Services-keine-brightgreen?style=flat-square)](#-datenschutz--sicherheit)
[![F-Droid](https://img.shields.io/badge/F--Droid-ready-lightgrey?style=flat-square)](https://f-droid.org/)

> 🔒 **Datenschutz** · Kein Tracking · Keine Werbung · Keine Google Services · Nutzerdaten lokal auf dem Gerät · eigene Cloudeinbindung optional · weitere Dienste optional

**Eine 100 %ige Eigenentwicklung der HundeWildnisSchule Manuela Ulbricht und Peter Jörg Ulbricht GbR, Freital**

[🌐 Website](https://wildnislehrer.com/hundewildnisapp/) · [📖 Funktionsübersicht](#-funktionsübersicht)

</div>

---

## 📑 Inhaltsverzeichnis

- [Über die App](#-über-die-app)
- [Datenschutz & Sicherheit](#-datenschutz--sicherheit)
- [Funktionsübersicht](#-funktionsübersicht)
  - [A · Hamburger-Menü](#a--hamburger-menü)
  - [B · Startseite (6 Kachelgruppen)](#b--startseite-6-kachelgruppen)
  - [C · Untere Navigationsleiste (Footer)](#c--untere-navigationsleiste-footer)
- [Technologie-Stack](#️-technologie-stack)
- [Berechtigungen](#-berechtigungen)
- [Installation](#-installation)
- [Download](#-download)
- [Mitmachen](#-mitmachen)
- [Lizenz](#-lizenz)
- [Danksagungen](#-danksagungen)

---

## 📱 Über die App

Die HundeWildnis App ist ein mobiler Begleiter für den Alltag mit dem Hund – vom täglichen Training über Nasenarbeit, Vitalwertmessung und Erste Hilfe bis zu GPS-Navigation und Wetteranalyse. Die Oberfläche ist auf Deutsch und Englisch verfügbar. Alle Funktionsbereiche teilen eine gemeinsame Datenbasis: die Hunde-Profile.

**Kernprinzipien:**
- Alle Nutzerdaten bleiben lokal auf dem Gerät – keine Cloud-Pflicht
- Keine proprietären Google-Bibliotheken, keine Google Services
- WebDAV-Synchronisation für geräteübergreifende Datensicherung (Nextcloud & kompatible Server)
- Freie Software unter **GPL-3.0-or-later**, Quelltext öffentlich; Veröffentlichung über Google Play Store und F-Droid (in Vorbereitung)

---

## 🔐 Datenschutz & Sicherheit

| Merkmal | Details |
|---|---|
| Datenhaltung | Lokal auf dem Gerät, keine Cloud-Pflicht |
| Tracking | Keines |
| Werbung | Keine |
| Analytics | Keine |
| Google Services | Nicht verwendet |
| Screenshot-Schutz | `FLAG_SECURE` über `SecureBaseActivity` |
| API-Verbindungen | Ausschließlich HTTPS/TLS |
| Zugangsdaten | AES256-GCM-verschlüsselt via `EncryptedSharedPreferences` |
| Datenweitergabe | Nur durch vom Nutzer ausgelöste oder aktivierte Funktionen (PDF/GPX/Teilen, WebDAV-Sync, Standortfreigabe) |
| Externe Dienste | Karte, Ortssuche, Routing und Wetter übermitteln die dafür nötigen Daten (u. a. Koordinaten, IP-Adresse) an den jeweiligen Dienst; Einzelheiten in der Datenschutzerklärung |

---

## 🧭 Funktionsübersicht

Die App gliedert sich in drei Bedienebenen: das **Hamburger-Menü** (App-weite Systemfunktionen), die **Startseite** mit sechs Kachelgruppen (die eigentlichen Funktionsmodule) und die **untere Navigationsleiste** als Footer (Wechsel zwischen Start, Kursen und Notfall).

---

### A · Hamburger-Menü

Erreichbar über das Drei-Punkte-Symbol rechts oben in der Toolbar – auf der Startseite ebenso wie in der Kursübersicht.

| Eintrag | Funktion |
|---|---|
| 🌐 Sprache / Language | Umschalten zwischen Deutsch und Englisch |
| ⚙️ Einstellungen | Öffnet Dialog mit: WebDAV-Synchronisation im Hintergrund ein/aus · Beschränkung auf WLAN · Benachrichtigungen zur Synchronisation ein/aus · eigener OpenRouteService-API-Key (eingeben/testen/löschen) · „Dienste & Server“ (Wetteranbieter mit eigenem Zugang, Overpass-Server) |
| 📦 Backup erstellen | Vollständige Sicherungsdatei in `Downloads/HundeWildnis_Backups`, anschließend Teilen-Angebot |
| 📥 Backup importieren | Dateiauswahl, Prüfung, Abfrage der Merge-Art (Hinzufügen/Ersetzen/Zusammenführen) vor der Wiederherstellung |
| 📖 Anleitung zur Nutzung | Kurzanleitung zu den wichtigsten Funktionen |
| 🛡️ Berechtigungen der App | Erläuterung der angeforderten Systemberechtigungen |
| 📜 Datenschutzerklärung | Zeigt die Datenschutzerklärung in der App (Deutsch/Englisch) |
| 📎 Impressum | Anbieterkennzeichnung |
| ℹ️ Über die App | Versionsnummer, Website- und Kontakt-Link |

**Zum ORS-Routing-Key:** Für die Routenberechnung trägst du in den Einstellungen deinen eigenen, kostenlosen OpenRouteService-Schlüssel ein (openrouteservice.org). Er wird verschlüsselt gespeichert. Bei Builds, die ein Entwickler mit einem eigenen Schlüssel in `local.properties` erstellt hat, dient dieser nur als Voreinstellung; F-Droid-Builds enthalten keinen Schlüssel. Ablauf der Routenberechnung: zunächst vollständige Route mit Höhenprofil/Oberflächen-/Wegtyp-Daten → bei Fehlschlag Route nur mit Höhendaten → letzter Fallback gestrichelte Luftlinie.

---

### B · Startseite (6 Kachelgruppen)

#### Gruppe 1 – Mentale Vorbereitung
| Kachel | Beschreibung |
|---|---|
| 🌬️ Entspannung | Geführte 4-Phasen-Atemübung (Ein-/Ausatmen/Halten, je 4 s) mit wachsendem/schrumpfendem Atemkreis, Vibration je Phasenwechsel, optionale Hintergrundmusik, Laufzeitanzeige |

#### Gruppe 2 – Trainingswerkzeuge
| Kachel | Kernfunktionen | Unterfunktionen |
|---|---|---|
| ⏱️ Tempo-Trainer | GPS-Geschwindigkeitsüberwachung als Hintergrunddienst | Limits 2,5/3,0/4,0 km/h laufend wechselbar · Vibration/Ton bei Überschreitung separat schaltbar · Live-Diagramm · Messintervall 30/60 s · eigenes Untermenü (Anleitung/Berechtigungen/Über) · Historie mit Löschfunktion · Export PDF/GPX/Teilen |
| 🔈 Lautstärke-Trainer | Schätzt die Lautstärke der eigenen Stimme und ordnet sie einer Sprechweise-Stufe zu | Kalibrierung erforderlich · 4 Stufen von A1 (unter 60 dB(A)) bis A4 (über 80 dB(A)) · Verlauf · PDF-Export · Schätzwert, kein Messgerät nach DIN EN 61672 |
| 🗣️ Sprach-Trainer | Stimmfrequenzanalyse, 5 Zielfrequenzen (108/216/324/432/648 Hz, ±5 Hz) · Erkennung und Zählung eigener Kommandos – **siehe Detailabschnitt unten** | Ganzheitliches oder Fokus-Training · Vibration/Ton unabhängig schaltbar, mit Testtaste · manuelle Mikrofon-Kalibrierung mit Live-Pegel · Kommandos einsprechen und verwalten · Kommandoerkennung mit 5-Sekunden-Regel · optionale GPS-Wegstrecke zwischen Kommandos · Hintergrundbetrieb bei ausgeschaltetem Bildschirm · Statistik je Sitzung · PDF-Export, Historie |
| ⏲️ Intervall-Timer | Konfigurierbarer Intervall-Timer | Aktiv/Pause 10–120 s, 1–20 Runden, Abkühlphase 0–300 s · 6 Schnellprofile (Standard/Welpe/Senior/Energiegeladen/Arbeitshund/Tierschutzhund) · automatischer Vorschlag nach Wesensmerkmalen · Ton/Vibration je Phase · Historie · Übergabe ans Trainingstagebuch |
| 📔 Trainingstagebuch | 18 Trainingskategorien je Hund, Wochenstatistik auf Hundekarte | Session-Erfassung (Dauer/Wiederholungen, Erfolg, Ablenkung, Schwierigkeit, Ort, Wetter, GPS, Notiz) · Fortschritt 0–100 % mit 5 Trainingsständen · Trend/Streak/Konsistenz · automatische Meilensteine · PDF-/CSV-Export gesamt, vollständiges Löschen je Hund |
| 📅 Aktivitätskalender | Monatskalender mit Trainingstagen | Tagesdetail per Tap · Vorausplanung mit automatischem Dauervorschlag und Erinnerung · 7-Tage-Vorschau mit Wettereignungs-Ampel |
| 🐾 Nasenarbeit | Regelbasiertes Expertensystem, 3 Disziplinen – **siehe Detailabschnitt unten** | Sechsstufiger Beratungs-Wizard (Wetter → Gelände → Boden → Trainingsstand → Empfehlung) · Vier-Schichten-Analyse · Kartenwerkzeug · Sitzungsdokumentation · Statistik, PDF-/CSV-Export je Hund |
| 🎾 Spiel und Spaß | Empfehlungssystem für spielerische Aktivitäten | Beratungs-Wizard (Ort → Gelände → Ausrüstung → Spielinhalt → Empfehlung) · Analyse · Vorschlag · Sitzungsdokumentation · Statistik, PDF-/CSV-Export je Hund |

##### Sprach-Trainer im Detail

**Mikrofon-Kalibrierung:** Ein Regler (−50 bis −20 dBFS) legt fest, ab welchem Pegel eine Eingabe überhaupt ausgewertet wird. Eine Live-Pegelanzeige und der Modus „Pegel testen“ zeigen den aktuellen Eingangspegel, ohne eine Sitzung zu starten. So lässt sich die Schwelle über dem Hintergrundgeräusch der Umgebung (Wind, Straße, Wald) einstellen. Werte unterhalb von etwa −48 dBFS haben wegen der internen Mindestkorrelation der Tonhöhenerkennung keine zusätzliche Wirkung. Der Wert wird gespeichert.

**Feedback bei Treffern:** Vibration und Ton sind unabhängig schaltbar. Eine Testtaste löst beide Signale sofort aus; ist die Medienlautstärke auf 0, weist die App darauf hin. Während des Feedbacks wird die Tonhöhenerkennung kurz ausgesetzt, damit der eigene Signalton nicht als Eingabe gewertet wird.

**Kommandos einsprechen:** Der Hundeführer spricht seine Kommandos selbst ein; sie bilden eine lokale Referenzdatenbank. Die Liste ist frei bearbeitbar (hinzufügen, umbenennen, löschen) und wird mit einer Standardliste vorbelegt (Deutsch: Sitz, Platz, Steh, Fuß, Hier, Geh · Englisch: Sit, Down, Stand, Heel, Come, Go). Je Kommando sind mindestens 3, höchstens 5 Aufnahmen erforderlich; Aufnahmen lassen sich abspielen und einzeln ersetzen. Empfehlung: in unterschiedlicher Tonlage und Lautstärke einsprechen, wie im Training üblich.

**Kommandoerkennung während der Messung:** Parallel zur Frequenzanalyse werden Äußerungen aus dem Mikrofonstrom abgetrennt und mit den eingesprochenen Kommandos verglichen (MFCC-Merkmale und Dynamic Time Warping, eigene Implementierung ohne Bibliothek). Ein Treffer wird nur gezählt, wenn er eindeutig ist; die Empfindlichkeit ist per Regler einstellbar. **5-Sekunden-Regel:** Wiederholt der Hundeführer dasselbe Kommando innerhalb von 5 Sekunden, wird die Wiederholung nicht mitgezählt (z. B. zur Motivation des Hundes), sondern separat als „ignoriert“ ausgewiesen. Erfasst werden Anzahl je Kommando und Zeitabstand zwischen den gezählten Kommandos.

**Wegstrecke zwischen Kommandos (optional, GPS):** Ist der Schalter aktiv und die Standortberechtigung erteilt, wird während der Messung der zurückgelegte Weg erfasst und jedem gezählten Kommando zugeordnet. Ausgewiesen werden die Strecke seit dem vorherigen gezählten Kommando (Mittel, Minimum, Maximum) und die Gesamtstrecke. Gespeichert wird je Kommando nur die bis dahin zurückgelegte Strecke in Metern; Koordinaten oder Wegpunkte werden nicht abgelegt. Fixes mit mehr als 25 m Ungenauigkeit und Ausreißer werden verworfen; bei Stillstand (gemeldete Geschwindigkeit unter 0,4 m/s) wird keine Strecke aufsummiert. Die Strecke fällt systembedingt um bis zu einige Meter zu kurz aus. Kommandos, die vor dem ersten GPS-Fix gesprochen werden, erhalten keine Streckenangabe.

**Hintergrundbetrieb (Handy in der Tasche):** Bei aktivem Schalter läuft während einer Messung ein Vordergrunddienst (Typ Mikrofon, bei aktiver Wegstrecke zusätzlich Standort) mit dauerhafter Benachrichtigung, und der Prozessor bleibt bei ausgeschaltetem Bildschirm aktiv (Teil-Wakelock, höchstens 4 Stunden). Mikrofonaufnahme, Erkennung und GPS-Auswertung laufen weiterhin in der Anwendung; der Dienst speichert und überträgt nichts. Beendet wird mit „Stopp“ in der App; ein Antippen der Benachrichtigung öffnet die Messung. Der Hintergrundbetrieb erhöht den Akkuverbrauch. In der Tasche ist das Signal gedämpft: Die Mikrofonöffnung sollte nicht verdeckt sein (z. B. obere Jackentasche, Mikrofon nach oben); Schwelle und Erkennung sind in dieser Haltung zu testen. Ab Android 13 muss die Benachrichtigungsberechtigung erteilt sein, damit die Benachrichtigung sichtbar ist; der Dienst arbeitet auch ohne sie.

**Protokoll:** Die Kommandoauswertung erscheint in der Sitzungsanzeige und im PDF-Export (Zusammenfassung, Zählung je Kommando, Ereignisliste mit Zeit, Kommando, Abstand, bei erfasster Wegstrecke auch Strecke, und Hinweis).

**Hinweise:** Die Erkennung arbeitet vollständig auf dem Gerät; Aufnahmen und Kommandoliste verlassen es nicht. Sie ist nicht mit einer allgemeinen Spracherkennung vergleichbar, sondern erkennt nur die selbst eingesprochenen Kommandos und ist stimm- und umgebungsabhängig. Das Mikrofon arbeitet nur, solange eine Messung oder der Pegeltest aktiv ist. Die Erkennung ist am zuverlässigsten, wenn das Handy frei in der Hand oder so platziert wird, dass das Mikrofon nicht verdeckt ist.

##### Nasenarbeit im Detail

**Zweck:** Nasenarbeit ist körperlich und mental anspruchsvoll; falsch dosiert (zu große Distanz, ungeeignetes Wetter, zu hohe Anforderung für den Trainingsstand) führt sie zu Frustration oder Überforderung statt zu Lernerfolg. Das Modul nimmt die Einschätzung „Ist die geplante Übung heute für meinen Hund angemessen?" ab und macht sie nachvollziehbar, statt sie dem Gefühl zu überlassen.

Beim ersten Aufruf erscheint ein Einwilligungsdialog, der erläutert, dass GPS-Standort (temporär, nicht gespeichert) und automatisch abgerufene Wetterdaten für die Empfehlung benötigt werden.

Der Beratungs-Wizard führt durch fünf Bildschirme mit Fortschrittsanzeige:

1. **Wetter** – automatischer Abruf von Temperatur, Windstärke (Beaufort), Windrichtung relativ zur geplanten Suchlinie, Luftfeuchtigkeit und WMO-Wettercode; alle Werte manuell korrigierbar
2. **Gelände** – Auswahl einer Sequenz aus Topografie-Typen (eben, Steigung, Kuppe, Hanglage, Mulde, Felsabbrüche u. a.) und Umgebungstypen (offen, Wald, Grünland, urban, Industrie u. a.); wahlweise Übernahme direkt aus dem Kartenwerkzeug
3. **Boden** – je Geländeabschnitt Bodentyp (21 Varianten) und Bodenzustand (trocken bis Schnee in drei Stärken) einzeln festlegbar
4. **Trainingsstand** – bisherige Leistung je Disziplin, Zeitpunkt der letzten Einheit und aktuelle Tagesverfassung des Hundes
5. **Empfehlung** – Ergebnis in sechs Abschnitten: empfohlene Länge/Fläche mit Schwierigkeitsgrad und geschätztem Spuralter (2 Min. bis 24 h, je nach Bodenfeuchte/Wind) · kontextabhängige Vorbereitungscheckliste (z. B. Pfotenschutz bei Frost/Schnee, Trinkpausen ab 25 °C) · Eignungs-Ampel für alle drei Disziplinen gleichzeitig (✅/⚠️/❌) · Signal-Tabs „OK/Warnung/Stopp/Wetter" mit Begründungen · Nachbereitungshinweise inkl. automatischem Steigerungsvorschlag · Rücksetzen-Funktion für einen erneuten Durchlauf

**Automatische Anpassung an Erholung und Tagesform:** Eine bereits am selben Tag absolvierte Einheit reduziert die empfohlene Distanz automatisch um 30 %, eine Einheit innerhalb der letzten 14 Tage um 15 %; hohe Tagesmotivation erhöht die Empfehlung dagegen um 10–20 %.

**Kartenwerkzeug** (separat aufrufbar): Strecke oder Suchfläche direkt auf einer OSM-Karte einzeichnen; die App berechnet automatisch Distanz/Fläche und liest zusätzlich Umgebungs-, Boden- und Topografiedaten der betroffenen Abschnitte aus offenen Kartendaten (Overpass) aus, um Schritt 2 und 3 des Wizards vorauszufüllen. Einzelne Abschnitte lassen sich auf reale Wege einrasten (Snap-to-Way).

**Level-System:** Je Disziplin steigt der Trainingsstand automatisch mit der Zahl absolvierter Sitzungen (Anfänger 0–49, Fortgeschritten 50–99, Erfahren 100–499, Experte 500+) und bestimmt damit die maximal empfohlene Distanz/Fläche und den Schwierigkeitsgrad.

#### Gruppe 3 – Outdoorwerkzeuge
| Kachel | Kernfunktionen | Unterfunktionen |
|---|---|---|
| 📝 Tagesnotizen | Notizen mit Text, Foto, Geodaten | Automatischer Wetter-/GPS-Abruf · Kamera/Galerie · PDF-/GPX-Export, Teilen, Löschen · Historie |
| 🌦️ Revier-Wetter | Umfassender Wetterbericht (OpenWeatherMap oder Open-Meteo, jeweils mit eigenem Zugang; ohne Zugang erscheint ein Hinweis). Mit OpenWeatherMap (kostenloser Tarif) entfallen UV, Sonnenscheindauer, Pollen und die Gewitter-Vorhersage | Temperatur/Wind/Luftdruck/UV · Pfotenwetter-Index · Tageslicht/Mondphase · 24h-/7-Tage-Vorschau · Luftqualität/Pollen · Wetter-Favoriten · Ortssuche · animierter Wetterhintergrund (abschaltbar) |
| ⛈️ Gewitterwarner | Zwei Funktionen: Blitz-Donner-Distanzrechner (offline) + Gewitterrisiko-Vorhersage | Zeitmessung Blitz→Donner, Ampel-Einstufung, Trend/Näherungsgeschwindigkeit/ETA bei Folgemessungen |
| 🗺️ Revier-Navigation | OSM-Karte, POI-Suche, Routing – **siehe Detailabschnitt unten** | 34 POI-Kategorien (3 km, Gewitterschutz 5 km) mit Untertyp-Erkennung und Flächen-/Wege-Umrissen · Routing Fuß/Fahrrad/Auto · Zwischenziele · Neuberechnung bei Abweichung, auch bei ausgeschaltetem Bildschirm · Favoriten · Zoom-Buttons, umschaltbares Bedienfeld |
| 🧭 Kompass | Digitale Orientierung + Himmelsberechnung | Sensor-Fallback-Kette · Sonne/Mond/Polaris-Anzeige inkl. Großer-Wagen-Uhrzeiger, alle 30 s aktualisiert, vollständig offline berechnet |
| ⛰️ Höhenmesser | GPS- und Barometer-Höhe | Automatische Barometer-Kalibrierung über die GPS-Höhe · ohne Abfrage externer Dienste (Standardatmosphäre 1013,25 hPa bis zur Kalibrierung) |

##### Revier-Navigation im Detail

**Zweck:** Ersetzt eine kommerzielle Navigations-App für die konkreten Bedürfnisse beim Gassigehen und Wandern mit Hund – wo ist der nächste Wasserzugang, wo herrscht Leinenzwang, wo ist ein Tierarzt in der Nähe, wie komme ich dorthin – ohne Google-Konto. Für Kartenkacheln, Ortssuche, Routing und das Wetter am Ziel werden die nötigen Daten an die jeweiligen Dienste übermittelt.

- **Kartendarstellung:** OpenStreetMap-Kachelkarte (OSMDroid), eigener Standort als Marker, feste Zoom-Buttons zusätzlich zur Zwei-Finger-Geste, Kompass-Ausrichtung
- **POI-Suche:** Auswahl einer von 34 Kategorien (Kategorienraster mit Icon und Farbe) → automatische Abfrage aller passenden Punkte, Wege und Flächen im Umkreis von 3 km (Gewitterschutz 5 km) über die Overpass-API; Ergebnisse erscheinen sowohl als Karten-Overlay als auch als sortierte Liste (nach Entfernung)
- **Zwei-Tap-Bedienlogik:** erster Tap auf einen Treffer öffnet ein Infofenster mit Entfernung, Richtung, verfügbaren Zusatzangaben (Adresse, Telefon, Öffnungszeiten, Leinenpflicht) sowie Untertyp-Bezeichnung, wo vorhanden; zweiter Tap bzw. eigener Button startet die Navigation dorthin
- **Flächen und Wege als echte Umrisse:** Naturschutzgebiete, Wanderwege oder Zeltplätze werden nicht als einzelner Punkt, sondern als tatsächliche Fläche (Polygon) bzw. Linie (Polyline) auf der Karte eingezeichnet
- **Textsuche:** freie Ortssuche zusätzlich zur Kategoriensuche
- **Favoriten:** beliebige Punkte dauerhaft speichern, frei sortierbar per Drag-and-Drop, als eigene Kategorie im Raster
- **Routing:** drei Profile – Fuß, Fahrrad (Geschwindigkeitsschätzung realistisch auf 10 km/h für die Begleitung eines Hundes gedeckelt), Auto; die Route wird entlang des tatsächlichen Wegverlaufs berechnet (nicht Luftlinie) und zeigt Höhenprofil sowie Anteile von Wegbelag und Wegtyp an; weicht man während der laufenden Navigation mehr als 30 m von der Route ab, wird automatisch neu berechnet
- **Zwischenziele:** während der Navigation lassen sich weitere Punkte als Zwischenziel einfügen
- **Navigation bei ausgeschaltetem Bildschirm:** GPS und Neuberechnung laufen über einen Vordergrunddienst weiter. Beim Verlassen der Route und beim Erreichen eines Zwischenziels vibriert das Gerät über eine Benachrichtigung; Zwischenziele werden dabei ohne Bestätigung übernommen. Standortwerte mit mehr als 40 m Ungenauigkeit werden ignoriert, neu berechnet wird höchstens alle 20 Sekunden
- **Grenzen:** keine Abbiegehinweise. Die Vibration setzt die Benachrichtigungsberechtigung voraus und kann durch „Nicht stören“ unterdrückt werden; Akkuoptimierungen mancher Hersteller können GPS drosseln. Beim Verlassen der Kartenansicht pausiert die Navigation
- **Live-Standort teilen:** der aktuelle Standort lässt sich jederzeit als Link über die Android-Teilen-Funktion versenden

**Untertyp-Erkennung:** Sammelkategorien wie „Notfall" fassen sehr unterschiedliche Objekte zusammen; die App leitet automatisch eine präzise Bezeichnung ab (z. B. „Defibrillator (AED)", „Hydrant", „Rettungswache", „Notruftelefon", „Arztpraxis") statt jeden Treffer nur „Notfall" zu nennen – im Ernstfall entscheidend, um schnell den richtigen Punkt zu erkennen.

#### Gruppe 4 – Hund, Sicherheit und Notfall
| Kachel | Kernfunktionen | Unterfunktionen |
|---|---|---|
| 🐕 Stammdaten | Beliebig viele Hundeprofile | Basis-/Identifikations-/Gesundheits-/Kontaktdaten · Gemeinsame Zeit · Timeline · Gesundheitskalender · Vitalwerte · Läufigkeitstracker · 6 Wesensmerkmal-Skalen, 11 Schnellprofile · Export (Text/QR/PDF/GPX) · eigenständige Notfallmeldung ab Profilkarte |
| ❤️ Pulscheck | Geführte Puls-/Atemfrequenzmessung | 15-s-Countdowns mit automatischer Hochrechnung · Bewertung nach Schulterhöhe · Kapillarfüllzeit, Schleimhautfarbe, Bewusstsein, Belastungsszenario · Übernahme in Notfallmeldung · Verlauf, CSV-Export |
| 🔍 Zeckenlupe | Digitale Lupe (Camera2 API) | 3 Filter (Wärmebild/Invertierung/Hoher Kontrast) · Antipp-Fokus · Freeze-Frame · Speichern in Galerie |
| 🌿 Gefahrenpflanzen | Offline-Datenbank, 55 Giftpflanzen | Saisonale Warnung · Textsuche, Toxizitäts-Filter, Saisonal-Umschalter · eigene Fotos je Pflanze · Verknüpfung mit Notfall-Assistent |
| 📍 Standortfreigabe | WebDAV-basierte Geräteortung – **siehe Detailabschnitt unten** | Bewegungsbasierte Uploads mit Heartbeat-Fallback · Akkustand-Anzeige · frei wählbares Geräte-Label · Karte mit Stale-Markierung · Routing zum Standort |
| 🚨 NOTFALL | Vierstufiger Erste-Hilfe-Assistent – **siehe Detailabschnitt unten** | Hund wählen → Unfall/Erkrankung → 17 Notfalltypen → Symptom-Check → Anleitung mit HLW-Timer und Countdown-Timer je nach Bedarf · Notfallmeldung mit PDF-Export |

##### Stammdaten im Detail

- **Gemeinsame Zeit:** zeigt, wie lange Mensch und Hund zusammenleben, ab Geburt, Kauf, Adoption oder Pflegestelle (ohne eigenes Startdatum ab Geburtsdatum)
- **Timeline:** führt Training, Nasenarbeit, Spiel und Spaß, Intervall-Timer, Vitalwerte, Läufigkeit und weitere Einträge chronologisch zusammen, mit Filtern nach Kategorie und Zeitraum, eigenen Einträgen und CSV-/PDF-Export
- **Gesundheitskalender:** Beobachtungen mit Kategorie, Symptomen, Schweregrad und Verlauf; Notfallmeldungen werden mit angezeigt

##### Standortfreigabe im Detail

**Zweck:** Beim gemeinsamen Wandern oder Trainieren in unübersichtlichem Gelände, bei getrennten Gruppen oder wenn eine Person mit dem Hund allein unterwegs ist, erlaubt diese Funktion es vertrauten Personen (z. B. Trainingspartnern, Familienmitgliedern), den eigenen Standort in Echtzeit mitzuverfolgen – etwa um sich im Wald wiederzufinden, im Ernstfall schnell Hilfe schicken zu können, oder um bei einer verabredeten Route zu sehen, wie weit jemand ist. Die Übertragung läuft ausschließlich über einen selbst gewählten WebDAV-Server, nicht über einen Standort-Dienst eines Drittanbieters.

- Ohne hinterlegte WebDAV-Zugangsdaten ist die Funktion gesperrt und verlinkt direkt zu den WebDAV-Einstellungen
- Nach Aktivierung läuft im Hintergrund ein Dienst, der den eigenen Standort automatisch überträgt; die Karte der Standortfreigabe zeigt die Standorte anderer, ebenfalls freigebender Geräte
- Nach einem Geräteneustart startet die Freigabe nicht selbstständig: Eine Benachrichtigung erinnert daran, sie wieder einzuschalten
- **Bewegungsbasierte Übertragung:** ein Upload erfolgt alle 60 Sekunden nur bei tatsächlicher Bewegung von mehr als 15 Metern; bei größerer Bewegung (> 20 m) sofort; im Stillstand nur alle 5 Minuten ein kurzes Status-Signal (Heartbeat), damit andere weiterhin erkennen können, dass das Gerät online ist – das schont spürbar den Akku, ohne dass bei aktiver Bewegung Genauigkeit verloren geht
- Jedes angezeigte Gerät zeigt zusätzlich seinen aktuellen **Akkustand** an, damit rechtzeitig erkennbar ist, wenn ein Gerät bald offline gehen könnte
- Standorte, die seit mehr als 10 Minuten nicht aktualisiert wurden, werden auf der Karte grau (veraltet) dargestellt
- Direktes Routing zu einem freigegebenen Standort ist mit einem Tap möglich (Fuß/Fahrrad/Auto)
- Jedes Gerät kann sich ein eigenes, frei wählbares Label geben (Standard: Gerätemodell), einzelne Geräte-Einträge lassen sich vom Server entfernen
- Beim ersten Aktivieren erscheint ein Hinweis, die App von der Akkuoptimierung des Systems auszunehmen, damit die Freigabe auch bei gesperrtem Bildschirm zuverlässig weiterläuft

##### NOTFALL-Assistent im Detail

**Zweck:** In einer akuten Notfallsituation mit dem Hund fehlt oft die Ruhe, sich an die richtigen Erste-Hilfe-Schritte zu erinnern oder alle notwendigen Angaben für einen Tierarzt oder Helfer zusammenzustellen. Der Assistent führt strukturiert durch die Einschätzung der Lage, liefert konkrete Handlungsanweisungen und erstellt parallel eine vollständige, teilbare Notfallmeldung.

**Ablauf in vier Schritten:**
1. **Hund auswählen** aus den vorhandenen Stammdaten (bei mehreren Hunden per Auswahldialog)
2. **Hauptkategorie wählen:** Unfall oder Erkrankung
3. **Konkrete Notfallart wählen** – 9 Unfalltypen (u. a. Verkehrsunfall, Blutungen/Wunden, Knochenbruch/Lahmheit, Ertrinken, Unterkühlung, Hitzschlag, Fremdkörper verschluckt, Vergiftung mit bekannter Substanz) und 8 Erkrankungstypen (u. a. Bewusstlosigkeit/Kollaps, Krampfanfall, Magendrehung, Atemnot, Blutungen ohne Unfall, Erbrechen/Durchfall, Vergiftung mit unbekannter Substanz, Allergische Reaktion)
4. **Symptom-Schnellcheck**, sofern für die gewählte Notfallart hinterlegt (7 der 17 Typen): kurze Ja/Nein-Fragen, die die Dringlichkeit direkt anhand der Antwort einschätzen (z. B. bei Hitzschlag: „Körpertemperatur über 40 °C?" wird als kritisch gewertet, wenn mit Ja beantwortet)

**Ergebnis – die Erste-Hilfe-Anleitung** enthält für jeden der 17 Notfalltypen: eine Liste typischer Symptome, nummerierte Sofortmaßnahmen in der richtigen Reihenfolge, getrennte Was-tun- und Was-nicht-tun-Listen sowie einen Hinweis zum sicheren Transport des Hundes. Je nach Notfallart wird zusätzlich automatisch eingeblendet:
- der **HLW-Timer** (bei Bewusstlosigkeit und Ertrinken) – automatisches Metronom für Herz-Lungen-Wiederbelebung: 30 Kompressionen in 15 Sekunden (120 pro Minute) gefolgt von 2 Beatmungen in 5 Sekunden, danach automatischer Neustart, mit Erinnerung alle 2 Minuten, den Puls erneut zu prüfen
- ein **einfacher Countdown-Timer** (z. B. bei Hitzschlag zur Kühlungsdauer, bei Krampfanfall zur Beobachtungszeit)

**Notfallmeldung:** Aus der Anleitung heraus lässt sich direkt eine Notfallmeldung anlegen, die auch unabhängig – etwa direkt von der Stammdaten-Profilkarte aus – aufgerufen werden kann, wenn keine geführte Anleitung benötigt wird. Sie übernimmt automatisch Symptomtitel und Dringlichkeitsstufe als Notiztext, erlaubt das Erfassen des aktuellen GPS-Standorts per Tastendruck sowie das Anhängen von Fotos, und erzeugt daraus ein PDF-Dokument mit:
- Symptom- und Zusatzangaben sowie GPS-Standort inklusive anklickbarem OpenStreetMap-Kartenlink
- vollständigen Stammdaten des Hundes (Name, Rasse, Geburtsdatum, Geschlecht, Kastrationsstatus, Gewicht, Schulterhöhe, Körperlänge, Chipnummer, Impfstatus, Vorerkrankungen, Besitzer)
- bei intakten, unkastrierten Hündinnen automatisch dem aktuellen Läufigkeitsstatus inklusive Warnhinweis, falls die Hündin gerade läufig ist – eine für Tierärzte relevante Zusatzinformation (u. a. für Narkose- und Blutungseinschätzung)
- allen angehängten Fotos

Die ausführliche Erste-Hilfe-Anleitung selbst wird bewusst nicht vollständig ins PDF übernommen (sie bleibt während des Notfalls in der App einsehbar); Tierarzt-Kontaktdaten aus den Stammdaten werden aktuell ebenfalls nicht automatisch übernommen und können bei Bedarf im freien Notizfeld ergänzt werden.

Das fertige PDF lässt sich mit einem Tap über die Android-Teilen-Funktion an Tierarzt, Tierrettung oder Begleitpersonen weitergeben; ein Begleittext sorgt dafür, dass auch Empfänger ohne PDF-Anwendung die wichtigsten Angaben direkt lesen können. Alle erstellten Meldungen bleiben in einer Verlaufshistorie erhalten.

#### Gruppe 5 – Informationen und Lernen
| Kachel | Beschreibung |
|---|---|
| 📰 Feed | RSS-, Atom- und JSON-Feeds nach eigener Wahl abonnieren, OPML-/Textlisten importieren und exportieren, Artikel im Leser lesen (ohne JavaScript, Bilder abschaltbar) |
| 🎧 Podcasts | Podcasts nach eigener Wahl abonnieren, OPML importieren/exportieren, Wiedergabe im Hintergrund mit Mediensteuerung und gemerkter Position, Liste aller Folgen der letzten 4 Wochen (neueste zuerst) |

Die Kachel **Kurse** (41 Kurse mit Lektionen, in der App gespeichert, ohne Internetverbindung lesbar) befindet sich in der Gruppe Mentale Vorbereitung.

#### Gruppe 6 – App-Service
| Kachel | Kernfunktionen | Unterfunktionen |
|---|---|---|
| 📦 Backup | Sicherung, Wiederherstellung, Synchronisation | Backup erstellen · Wiederherstellen (3 Merge-Modi) · WebDAV-Sync (Hub-and-Spoke, 15 selektive Datenbereiche) · Standortfreigabe-Zugriff · Speicher bereinigen |
| 💛 Freiwillige Unterstützung | Freiwillige Finanzierung (ohne Gegenleistung) | PayPal · Buy Me a Coffee (Zahlung beim jeweiligen Anbieter, dessen Bedingungen gelten) · kostenlos: bewerten, teilen |

---

### C · Untere Navigationsleiste (Footer)

Durchgehend sichtbare Navigationsleiste am unteren Bildschirmrand mit drei Einträgen:

| Eintrag | Funktion |
|---|---|
| 🏠 Start | Zurück zur Kachel-Startseite |
| 🎓 Kurse | Kursübersicht, 41 Kurse mit Lektionen |
| 🚨 Notfall | Öffnet direkt den Erste-Hilfe-Assistenten (bei mehreren Hunden mit Auswahl) |

---

## 🛠️ Technologie-Stack

```
Sprache          Kotlin 100 %
Android          7.0 – 16  (API 24 – 36)
Version          27.92 (Build 148)
Architektur      Activity-basiert + Kotlin Coroutines
UI               Android Views · ViewBinding · Material Design
```

| Kategorie | Bibliothek / Dienst |
|---|---|
| Karten | OSMDroid (OpenStreetMap) |
| Routing | OpenRouteService (Fuß/Fahrrad/Auto) |
| Wetter | Anbieter-Auswahl in „Dienste & Server“: OpenWeatherMap (eigener Schlüssel) oder Open-Meteo (eigene Adresse/Schlüssel); kein vorbelegter Dienst |
| Gelände / POI | Overpass API (OpenStreetMap) |
| Ortssuche | Nominatim (OpenStreetMap) |
| QR-Code | ZXing |
| Astronomische Berechnung | Eigene Implementierung nach Jean Meeus (`SkyCalculator`) |
| Diagramme | MPAndroidChart |
| Kamera | Camera2 API |
| PDF | Eigene Ausgabe auf Basis von `android.graphics.pdf.PdfDocument` (keine Bibliothek) |
| Bilder | Coil |
| Hintergrund | WorkManager |
| Netzwerk | HttpURLConnection |
| JSON | Gson |
| Sichere Einstellungen | EncryptedSharedPreferences (AES256-GCM) |
| WebDAV | HttpURLConnection + Reflection-Workaround (PROPFIND/MKCOL) |
| Build | Gradle Kotlin DSL |

**Keine Google Play Services · Kein Tracking · Kein Ad-SDK · Kein Crash-Reporting an Dritte**

---

## 🔑 Berechtigungen

| Berechtigung | Verwendung |
|---|---|
| `INTERNET` | Wetter, Karte, WebDAV-Sync |
| `ACCESS_FINE_LOCATION` | Navigation, Orte in der Nähe, Standortfreigabe, Tempo-Trainer, Sprach-Trainer (optionale Wegstrecke), Notfallmeldung, Tagesnotizen, Trainingstagebuch, Nasenarbeit, Wetter, Gewitterwarner, Aktivitätskalender, Kompass, Höhenmesser |
| `ACCESS_COARSE_LOCATION` | Standort-Fallback |
| `ACCESS_NETWORK_STATE` | Netzwerk-Bedingung der WebDAV-Synchronisation (WorkManager: Verbindung bzw. nur WLAN) |
| `FOREGROUND_SERVICE` / `FOREGROUND_SERVICE_LOCATION` | GPS-Tracking (Tempo-Trainer, Standortfreigabe, Navigation, Sprach-Trainer) |
| `FOREGROUND_SERVICE_MICROPHONE` | Sprach-Trainer: Messung bei ausgeschaltetem Bildschirm |
| `FOREGROUND_SERVICE_MEDIA_PLAYBACK` | Podcast-Wiedergabe im Hintergrund |
| `WAKE_LOCK` | Prozessor aktiv halten bei Sprach-Trainer-Messung, Standortfreigabe, Podcast-Wiedergabe und Neuberechnung der Route |
| `REQUEST_IGNORE_BATTERY_OPTIMIZATIONS` | Hinweis zur Ausnahme von der Akkuoptimierung (Standortfreigabe) |
| `RECEIVE_BOOT_COMPLETED` | Erinnerung nach Geräteneustart, falls die Standortfreigabe zuvor aktiv war |
| `CAMERA` | Zeckenlupe, Fotos für Notizen, Notfall-PDF, Gefahrenpflanzen, Nasenarbeit |
| `RECORD_AUDIO` | Sprach-Trainer (Frequenzanalyse, Kalibrierung, Aufnahme und Erkennung eigener Kommandos) und Lautstärke-Trainer – ausschließlich lokal |
| `POST_NOTIFICATIONS` | Navigationshinweise, Vordergrunddienste, Tempo-Trainer-Warnungen, Läufigkeits- und Trainingserinnerungen, Standortfreigabe, WebDAV-Synchronisation |
| `VIBRATE` | Feedback in Navigation, Tempo-Trainer, Sprach-Trainer, Entspannung, Intervall- und Notfall-Timern |
| `READ_EXTERNAL_STORAGE` (bis Android 12L) | Backup-Import, Foto-Auswahl |
| `WRITE_EXTERNAL_STORAGE` (bis Android 9) | Backup-Export, PDF/GPX-Export |

---

## 📲 Installation

| Anforderung | Details |
|---|---|
| Android | 7.0 (API 24) oder höher |
| Internet | Für Karte, Wetter, WebDAV-Sync (Kurse sind in der App gespeichert) |
| GPS | Optional – für Navigation, Tempo-Trainer, Nasenarbeit, Kompass-Himmelsberechnung |
| ORS-API-Key | Für Routing erforderlich – eigener Schlüssel (kostenlos bei openrouteservice.org) |
| Wetter-Zugang | Für Wetter erforderlich – eigener Schlüssel von OpenWeatherMap (openweathermap.org) oder eigener Open-Meteo-Zugang |

---

## 📥 Download

Die App ist im Google Play Store verfügbar; eine Veröffentlichung auf F-Droid ist in Vorbereitung:

▶ [play.google.com/store/apps/details?id=com.hundewildnis.app](https://play.google.com/store/apps/details?id=com.hundewildnis.app)


---

## 🤝 Mitmachen

Issues und Pull Requests sind willkommen. Bitte kontaktiert uns gern.

- 📬 [wildnislehrer.com/kontakt](https://wildnislehrer.com/informationen/kontakt/)

---

## 📄 Lizenz

Die HundeWildnis App ist freie Software: Du kannst sie unter den Bedingungen der **GNU General Public License, Version 3 oder (nach deiner Wahl) jeder späteren Version** weitergeben und verändern. Den Lizenztext findest du in [`LICENSE`](LICENSE), Hinweise zu Schrift, Bibliotheken und externen Diensten in [`NOTICE.md`](NOTICE.md).

---

## 👥 Entwickler

**HundeWildnisSchule Manuela Ulbricht und Peter Jörg Ulbricht GbR** · Freital

- 🌐 [wildnislehrer.com](https://wildnislehrer.com)

---

## 🙏 Danksagungen

- Kartendaten © [OpenStreetMap Contributors](https://www.openstreetmap.org/copyright) (ODbL)
- Wetterdaten je nach gewähltem Anbieter: © [OpenWeather](https://openweathermap.org/) bzw. © [Open-Meteo](https://open-meteo.com/) (CC BY 4.0)
- Routing © [OpenRouteService](https://openrouteservice.org/) (HeiGIT gGmbH)
- Astronomische Berechnungsgrundlage: Jean Meeus, *Astronomical Algorithms*

---

<div align="center">

Entwickelt mit 💚 für Hunde und ihre Menschen

[🌐 wildnislehrer.com](https://wildnislehrer.com) · [📱 Play Store](https://play.google.com/store/apps/details?id=com.hundewildnis.app)

</div>
