# Random Teleport

A small Fabric mod for Minecraft 26.3 that adds one command, `/rtp`. The player who types it is
teleported to a random spot on the surface, 500 to 5000 blocks from the world spawn, so you can
start somewhere new or get away from a crowded area. Like `/tp` and the F3 + F4 game mode
switcher, it needs operator rights — or cheats turned on in single player — unless the server
lets every player use it (see [Who can use it](#user-content-who-can-use-it)).

*[Po polsku niżej.](#user-content-po-polsku)*

<p><img src="src/main/resources/assets/random-teleport/icon.png" width="160" alt="Random Teleport icon"></p>

![Right after /rtp: a new spot on the surface and the coordinates in the chat](screenshots/rtp.png)

Tested on a MacBook Air M5 with Minecraft 26.3 and Fabric Loader 0.19.5 on a server, November
2026.

## Install

1. Have a Minecraft 26.3 profile or server with [Fabric Loader](https://fabricmc.net/use/) — in
   the Modrinth App or Prism Launcher, just pick Fabric when creating the profile.
2. Download the `.jar` from [Releases](https://github.com/EnderNoch/Random-Teleport-Command/releases)
   and put it in the `mods` folder: the profile's for single player and LAN worlds, the
   server's for a server.
3. Start the game or the server and type `/rtp`.

## Who can use it

By default `/rtp` is a cheat, like `/tp` and the F3 + F4 game mode switcher: operators can use
it, and in single player it works when cheats are on (**Allow Cheats** when creating the world,
or **Open to LAN → Allow Cheats**). Players without those rights don't see it at all.

A server decides once for everyone, with a line in `server.properties`. Until that line is
there, every operator who joins gets a chat message saying `/rtp` isn't set up yet, with two
commands to click:

- `/rtp allplayers true` — every player can use `/rtp`, like on survival servers; the other
  commands stay locked as before.
- `/rtp allplayers false` — only operators, and the message stops.

The command writes `rtp-all-players=true` (or `false`) into `server.properties` and takes effect
at once, without a restart; the line can also be added by hand. `/rtp allplayers` alone shows
the current setting. Only operators who can kick and ban (level 3) can change it.

## Good to know

- **The spot is checked before you land.** The mod looks at the top block and skips water, lava,
  fire, magma, cactus, berry bushes, powder snow and anything you would get stuck in. It keeps
  drawing new spots until one is safe and never gives up, like the `/rtp` of big servers: one
  `/rtp` always lands you somewhere. Oceans and rivers are skipped by their biome straight from
  the world generator, without loading them; if the search takes a moment, the chat says
  *Looking for a safe spot...*, and it goes on a few spots per tick, so the server does not
  freeze.
- **It stays inside the world border.** On a world with a small border the spot is pulled in
  from the edge.
- **Overworld and the End only.** In the Nether there is no open sky to land on, so `/rtp`
  refuses with a message. In the End you land on an island, never in the void.
- **Only on the server.** Players don't need the mod in their game to use `/rtp` on a server
  that has it; in single player the game runs its own server, so there it goes into the
  profile's `mods`. Its messages are in English or Polish, following the language each
  player's game is set to.
- **Fabric API is not needed.** The mod uses only Fabric Loader.
- **It may take a moment.** The spot is usually in a part of the world nobody has visited, which
  the game has to generate first, like when you fly into new land.

## Building

Gradle and Fabric Loom need JDK 25:

```
./gradlew build
```

The mod ends up in `build/libs/`.

## License

MIT, see [LICENSE](LICENSE).

Not an official Minecraft product. Not approved by or associated with Mojang or Microsoft.

---

## Po polsku

*[In English above.](#user-content-random-teleport)*

Mały mod Fabric do Minecrafta 26.3, który dodaje jedną komendę, `/rtp`. Gracz, który ją wpisze,
zostaje przeniesiony w losowe miejsce na powierzchni, od 500 do 5000 bloków od spawnu świata, żeby
zacząć gdzieś od nowa albo uciec z zatłoczonej okolicy. Tak jak `/tp` i przełącznik trybu gry
F3 + F4 wymaga uprawnień operatora (albo włączonych kodów w grze jednoosobowej), chyba że serwer
pozwoli używać jej wszystkim graczom (zobacz [Kto może jej używać](#user-content-kto-może-jej-używać)).

<p><img src="src/main/resources/assets/random-teleport/icon.png" width="160" alt="Ikona Random Teleport"></p>

![Zaraz po /rtp: nowe miejsce na powierzchni i współrzędne na czacie](screenshots/rtp-pl.png)

Sprawdzony na MacBooku Air M5 z Minecraftem 26.3 i Fabric Loaderem 0.19.5 na serwerze, listopad
2026.

### Instalacja

1. Przygotuj profil albo serwer Minecraft 26.3 z [Fabric Loaderem](https://fabricmc.net/use/): w
   Modrinth App albo Prism Launcherze wystarczy wybrać Fabric przy tworzeniu profilu.
2. Pobierz plik `.jar` z [Releases](https://github.com/EnderNoch/Random-Teleport-Command/releases) i wrzuć
   go do folderu `mods`: profilu przy grze jednoosobowej i światach LAN, serwera przy serwerze.
3. Uruchom grę albo serwer i wpisz `/rtp`.

### Kto może jej używać

Domyślnie `/rtp` jest kodem, tak jak `/tp` i przełącznik trybu gry F3 + F4: mogą jej używać
operatorzy, a w grze jednoosobowej działa przy włączonych kodach (**Zezwalaj na polecenia** przy
tworzeniu świata albo **Otwórz w sieci LAN → Zezwalaj na polecenia**). Gracze bez tych uprawnień
w ogóle jej nie widzą.

Serwer ustawia to raz dla wszystkich, linią w `server.properties`. Dopóki tej linii nie ma, każdy
operator po wejściu dostaje na czacie wiadomość, że `/rtp` nie jest jeszcze ustawione, z dwiema
komendami do kliknięcia:

- `/rtp allplayers true`: każdy gracz może używać `/rtp`, jak na serwerach survival; pozostałe
  komendy zostają zablokowane jak wcześniej.
- `/rtp allplayers false`: tylko operatorzy, a wiadomość przestaje się pokazywać.

Komenda wpisuje `rtp-all-players=true` (albo `false`) do `server.properties` i działa od razu, bez
restartu; linię można też dopisać ręcznie. Samo `/rtp allplayers` pokazuje obecne ustawienie.
Zmieniać je mogą tylko operatorzy, którzy mogą wyrzucać i banować (poziom 3).

### Dobrze wiedzieć

- **Miejsce jest sprawdzane, zanim wylądujesz.** Mod patrzy na najwyższy blok i pomija wodę, lawę,
  ogień, magmę, kaktusy, krzaki jagód, sypki śnieg i wszystko, w czym można utknąć. Losuje kolejne
  miejsca, aż trafi na bezpieczne, i nigdy się nie poddaje, jak `/rtp` na dużych serwerach: jedno
  `/rtp` zawsze gdzieś przenosi. Oceany i rzeki odrzuca po biomie prosto z generatora świata, bez
  wczytywania ich; jeśli szukanie chwilę trwa, na czacie pojawia się *Szukam bezpiecznego
  miejsca...*, a mod sprawdza kilka miejsc na tick, więc serwer się nie zacina.
- **Zostaje w granicy świata.** W świecie z małą granicą miejsce jest przesuwane od krawędzi do
  środka.
- **Tylko Overworld i End.** W Netherze nie ma otwartego nieba, na którym można wylądować, więc
  `/rtp` odmawia z komunikatem. W Endzie lądujesz na wyspie, nigdy w pustce.
- **Tylko na serwerze.** Gracze nie potrzebują moda w swojej grze, żeby używać `/rtp` na serwerze,
  który go ma; w grze jednoosobowej gra uruchamia własny serwer, więc tam mod idzie do folderu
  `mods` profilu. Jego wiadomości są po angielsku albo po polsku, zależnie od języka ustawionego w
  grze każdego gracza.
- **Fabric API nie jest potrzebne.** Mod używa tylko Fabric Loadera.
- **Może to chwilę potrwać.** Miejsce jest zwykle w części świata, w której nikt jeszcze nie był, i
  gra musi ją najpierw wygenerować, jak przy lataniu w nowe tereny.

### Budowanie

Gradle i Fabric Loom potrzebują JDK 25:

```
./gradlew build
```

Mod ląduje w `build/libs/`.

### Licencja

MIT, zobacz [LICENSE](LICENSE).

To nie jest oficjalny produkt Minecraft. Nie jest zatwierdzony przez Mojang ani Microsoft ani z
nimi powiązany.
