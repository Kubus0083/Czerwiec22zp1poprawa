# Domek w górach - Aplikacja Mobilna (Egzamin INF.04 / EE.09)

Aplikacja mobilna przygotowana w ramach zadania egzaminacyjnego "Domek w górach".

---

## 📋 Podstawowa funkcjonalność
1. **Interfejs użytkownika (Layout XML)**:
   - Tytuł "Domek w górach" o największym rozmiarze czcionki w aplikacji.
   - Zdjęcie `obraz.jpg` dopasowane do szerokości ekranu.
   - Trzy przyciski umieszczone obok siebie w układzie horyzontalnym: **POLUB**, **USUŃ**, **ZAPISZ**.
   - Kolor tła układu przycisków i samych przycisków: Teal (`#008080`), kolor tekstu: biały (`#FFFFFF`).
   - Wyrównany do prawej napis pokazujący aktualną liczbę polubień (np. "0 polubień", "5 polubień").
   - Szara linia horyzontalna (Gray `#808080`, 1dp).
   - Sekcja opisu z pogrubionym nagłówkiem "Opis" oraz treścią w kolorze szarym (`#808080`).
   - Margines wewnętrzny górny (padding-top): 20dp.

2. **Działanie licznika**:
   - Przycisk **POLUB** zwiększa wartość licznika o 1.
   - Przycisk **USUŃ** zmniejsza wartość licznika o 1. Wartość nie może spaść poniżej 0.
   - Stan licznika jest na bieżąco aktualizowany pod przyciskami.

---

## 🚀 Rozszerzona funkcjonalność (Dodatkowe elementy)
Do aplikacji zostały dodane następujące rozszerzenia funkcjonalne:

1. **Trwałość danych (`SharedPreferences`)**:
   - Naciśnięcie przycisku **ZAPISZ** powoduje trwałe zapisanie aktualnego stanu polubień w pamięci urządzenia.
   - Przy ponownym uruchomieniu aplikacji poprzednio zapisana liczba polubień jest automatycznie wczytywana.

2. **Komunikaty powiadomień (`Toast`)**:
   - Po kliknięciu przycisku **ZAPISZ** wyświetla się komunikat `Toast` informujący o pomyślnym zapisaniu liczby polubień (np. *"Zapisano stan polubień: 5"*).
   - W przypadku próby odjęcia polubień gdy licznik wynosi 0, pojawia się powiadomienie `Toast`: *"Liczba polubień nie może być niższa niż 0"*.

3. **Resetowanie licznika (Long Click na przycisku USUŃ)**:
   - Długie przytrzymanie przycisku **USUŃ** umożliwia szybkie wyzerowanie licznika do wartości 0, czemu towarzyszy powiadomienie `Toast`: *"Licznik polubień został zresetowany do 0"*.

---

## 📁 Struktura folderu `mobilna` (do nagrania na płytę)
W katalogu `mobilna/` znajdują się:
- `mobilna.zip` – archiwum z pełnym projektem Android Studio.
- `activity_main.xml` – plik układu interfejsu użytkownika.
- `MainActivity.java` – plik źródłowy logicznej obsługi interfejsu.
- `README.md` – niniejszy dokument opisujący funkcjonalność i rozszerzenia.
