# Random Teleport

A small Fabric mod for Minecraft 26.3 that adds one command, `/rtp`. The player who types it is
teleported to a random spot on the surface, 500 to 5000 blocks from the world spawn, so you can
start somewhere new or get away from a crowded area. Like `/tp` and the F3 + F4 game mode
switcher, it needs operator rights — or cheats turned on in single player — unless the server
lets every player use it (see [Who can use it](#who-can-use-it)).

*[Po polsku niżej.](#po-polsku)*

<p><img src="src/main/resources/assets/random-teleport/icon.png" width="160" alt="Random Teleport icon"></p>

Tested on a MacBook Air M5 with Minecraft 26.3 and Fabric Loader 0.19.5 on a server, November
2026.

## Install

1. Have a Minecraft 26.3 profile or server with [Fabric Loader](https://fabricmc.net/use/) — in
   the Modrinth App or Prism Launcher, just pick Fabric when creating the profile.
2. Download the `.jar` from [Releases](https://github.com/EnderNoch/Random-Teleport/releases)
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
  fire, magma, cactus, berry bushes, powder snow and anything you would get stuck in. It tries
  up to 16 random spots and tells you if none of them was safe, so you can just type `/rtp`
  again.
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

Mały mod Fabric do Minecrafta 26.3, który dodaje jedną komendę, `/rtp`. Gracz, który ją wpisze,
zostaje przeniesiony w losowe miejsce na powierzchni, od 500 do 5000 bloków od spawnu świata —
żeby zacząć gdzieś od nowa albo uciec z zatłoczonej okolicy. Tak jak `/tp` i przełącznik trybu
gry F3 + F4 wymaga uprawnień operatora — albo włączonych kodów w grze jednoosobowej — chyba że
serwer pozwoli używać jej wszystkim graczom.

Instalacja: profil albo serwer Minecraft 26.3 z [Fabric Loaderem](https://fabricmc.net/use/)
(w Modrinth App albo Prism Launcherze wystarczy wybrać Fabric przy tworzeniu profilu), potem plik
`.jar` z [Releases](https://github.com/EnderNoch/Random-Teleport/releases) do folderu `mods` —
profilu przy grze jednoosobowej i świecie LAN, serwera przy serwerze. Potem w grze `/rtp`.

Kto może jej używać: domyślnie `/rtp` jest kodem jak `/tp` i F3 + F4 — mogą jej używać
operatorzy, a w grze jednoosobowej działa przy włączonych kodach (**Zezwól na kody** przy
tworzeniu świata albo **Otwórz w sieci LAN → Zezwól na kody**). Gracze bez tych uprawnień w ogóle
jej nie widzą. Serwer ustawia to raz dla wszystkich linią w `server.properties`. Dopóki jej nie ma,
każdy operator po wejściu dostaje na czacie wiadomość, że `/rtp` nie jest ustawione, z dwiema
komendami do kliknięcia: `/rtp allplayers true` (każdy gracz, reszta komend dalej zablokowana)
albo `/rtp allplayers false` (tylko operatorzy, wiadomość znika). Komenda dopisuje
`rtp-all-players=true` (albo `false`) do `server.properties` i działa od razu, bez restartu;
linię można też dopisać ręcznie. Samo `/rtp allplayers` pokazuje obecne ustawienie. Zmieniać mogą
operatorzy z poziomem 3 (kick i ban). Wiadomości są po polsku albo po angielsku, zależnie od języka
gry gracza.

Sprawdzone na MacBooku Air M5 z Minecraftem 26.3 i Fabric Loaderem 0.19.5 na serwerze, listopad
2026.

- **Miejsce jest sprawdzane przed lądowaniem.** Mod pomija wodę, lawę, ogień, magmę, kaktusy,
  krzaki jagód, sypki śnieg i wszystko, w czym można utknąć. Próbuje do 16 losowych miejsc,
  a jeśli żadne nie jest bezpieczne, mówi o tym — wystarczy wpisać `/rtp` jeszcze raz.
- **Nie wychodzi poza granicę świata** — przy małej granicy miejsce jest przesuwane do środka.
- **Tylko Overworld i End.** W Netherze nie ma otwartego nieba, więc `/rtp` odmawia
  z komunikatem. W Endzie lądujesz na wyspie, nigdy w pustce.
- **Tylko po stronie serwera** — gracze nie potrzebują moda, żeby używać `/rtp` na serwerze,
  który go ma; w grze jednoosobowej gra uruchamia własny serwer, więc tam mod idzie do `mods`
  profilu.
- **Fabric API nie jest potrzebne** — wystarczy sam Fabric Loader.
- **Może chwilę potrwać** — miejsce jest zwykle w części świata, w której nikt nie był, i gra musi
  ją najpierw wygenerować, jak przy lataniu w nowe tereny.

Licencja MIT. To nie jest oficjalny produkt Minecraft; nie jest zatwierdzony przez Mojang ani
Microsoft ani z nimi powiązany.
