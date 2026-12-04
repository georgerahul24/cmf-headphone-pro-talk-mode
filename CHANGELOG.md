# Changelog

All versions are on the [Releases page](https://github.com/georgerahul24/cmf-headphone-pro-talk-mode/releases). Android and Mac share version numbers.

## 2.13.12

- **The Connect button now opens Bluetooth settings** (phone, Fire TV and Mac). The app no longer tries to connect the headphones itself. Connect them in Bluetooth settings, and the app links up by itself once they are connected. On a Fire TV without a Bluetooth page the app can open, it opens Settings.

## 2.13.11

- **Android: talk mode pauses and resumes music the 2.13.9 way again.** The real pause from 2.13.10 didn't work, so it is removed. Talk mode takes over the audio for a while, and the music app resumes by itself when talk mode ends. The 2.13.9 fix stays: music that restarts after a notification or call is paused again.

## 2.13.10

- **Android: talk mode now pauses your music for real**, like pressing pause in the music app. Notifications and calls can't start it again. When talk mode ends, it tells the same app to play. This needs Notification access (the same one Auto EQ uses). Without it, or if the music app ignores the pause, talk mode uses the old way (taking over the audio for a while). This is a test: on newer Android, music resumed from the background could play with no sound before 2.13.1. If that happens again, this goes back.

## 2.13.9

- **Talk mode no longer gets stuck on.** Before, it could stay on for hours after you took the headphones off, and the screen kept saying "talking". Now it ends when:
  - the headphones disconnect (turned off or out of range). The music stays paused, so it doesn't play from the speaker.
  - it has been on for the battery saver time. With the battery saver off, this is now 1 hour (before, it never ended). The headphones can't tell if they are worn, so a timer is the only way.
  - you change the noise mode with the headphone button or in Nothing X. The new mode stays.
  - you pick another noise mode in the app. Before, the app kept talk mode on with the wrong mode.
- **Android: music no longer starts again during talk mode after a notification or call.** Before, if the music app restarted twice in a row (a notification sound, then the audio coming back), the app thought you had pressed play yourself and let it play. Now a restart within 20 seconds of a notification or call is always paused again. If the music app takes the audio for itself, talk mode notices right away. If talk mode still holds the audio, it presses pause straight away instead of waiting.
- Talk mode can't be turned on while the headphones aren't connected.
- Quitting the Mac app, or the phone service stopping, ends talk mode first, so the headphones don't stay in Transparency.
- On Mac, the talk timer now also runs while audio plays (with "lower the volume" talk mode).

## 2.13.8

- **Hearing safety is removed** (the weekly sound dose ring and the loud listening notices). It guessed loudness from the volume slider, and that guess was often far off. The Fire TV's volume stays at maximum while you change it elsewhere, so every hour of TV counted as very loud, and the total synced to the phone and Mac too. The real loudness can't be measured: the headphones don't report it, and the apps can't hear what plays. Its saved data is deleted.
- **Pop, Rock and Classical are now Nothing's own presets.** The app switches on the factory presets built into the headphones, so they sound exactly like in Nothing X. Nothing doesn't publish their curves, so the app says "Nothing preset" instead of drawing one.
- **Movie is back to its fuller 2.13.6 sound** (rumble 30 Hz +6, boom 70 Hz +4.5, dialogue 2.5 kHz +5.5, sparkle 10.5 kHz +4.5). Nothing has no Movie preset, so Movie stays the app's own curve.
- **`eq.json` is the only source of EQ values.** The apps no longer have any EQ values of their own. Each build ships a copy of `eq.json`, and the newer of that copy and the latest download is used. Preset descriptions and a note for every band are in `eq.json` too. CI checks the file before every build.
- `eq.json` can set `"factory"` on a preset to use Nothing's preset instead of the bands. The bands in it are back to 2.13.6 too, so apps on 2.13.7 also stop sounding tamed.

## 2.13.7

- **Lighter, cleaner EQ in every preset.** Tighter bass, natural vocal body, no shouty upper mids and a softer top:
  - Pop: bass shelf 105 Hz +2, deep bass 50 Hz +1, 250 Hz -1, 2.3 kHz +1, 3.8 kHz +1, air 12 kHz +1.5.
  - Movie: rumble 30 Hz +3, boom 70 Hz +2, 220 Hz -1.5, voice body 1 kHz +1.5, dialogue 2.5 kHz +2, 3.8 kHz +1.5, sparkle 10.5 kHz +2.
  - Rock: bass shelf 90 Hz +2, kick 60 Hz +1.5, 300 Hz -1.5, crunch 1.5 kHz +2, bite 3 kHz +1.5, 4.2 kHz +1.5, sparkle 10 kHz +2.
  - Classical: depth 40 Hz +1.5, 250 Hz -1, body 700 Hz +1.5, presence 2.5 kHz +1.5, detail 4 kHz +1.5, air 12 kHz +1.5.
- **Check for updates also checks the EQ tuning,** on Android, Fire TV and Mac, and shows the result. Android also checks it every 12 hours (before, only when the app started), even with auto-update off. New tuning skips GitHub's few-minute cache.
- **Pause mode keeps the music paused while you talk.** If a call, notification or alarm makes the music app start again, talk mode pauses it again. If an app ignores the pause, talk mode presses pause for it. If you start the music yourself after that, it is left alone.
- **Fire TV fits on one screen.** Three columns, no scrolling and nothing cut off, on any TV size.
- Fixes: the usage chart says Today and Yesterday on the right days again. The phone's usage chart opens on today. The hearing record is kept for 30 days like the comments say (the weekly dose still uses the last 7). A bad EQ file no longer changes the tuning name shown.

## 2.13.6 - 2026-11-15

- Show the active EQ tuning revision and UTC update timestamp in the Android phone, Fire TV, and macOS EQ screens.
- Added live EQ configuration updates from the repository with cached, validated bundled fallbacks.

## 2.13.5

- Corrected the Android phone build import for the expanded 30-day usage chart.

## 2.13.4

- **More present vocals and cleaner instrument separation** across the presets, with a little more sub-bass rumble that stays distinct from the low mids:
  - Movie: more rumble and dialogue presence, with a deeper 220 Hz separation cut.
  - Pop: more deep bass, vocal body and vocal presence, with a deeper 250 Hz separation cut.
  - Rock and Classical: more instrument and vocal presence while retaining their existing bass character.
- Android phone, Android TV/Fire TV and macOS now use the same latest EQ values.
- Usage history now keeps and shows 30 calendar days, plus a rolling 24-hour total; older events remain available in the history export.
- The Fire TV screen groups the main headphone controls into a clearer primary panel.

## 2.13.3

- **A bit more bass and a bit more clarity in every preset** (+0.5 dB steps). To keep the extra bass clean, the low-mid mud cut is 0.5 dB deeper, and the top end has a little more air:
  - Movie: rumble 30 Hz +4.5, boom 70 Hz +3, mud cut 220 Hz -4, air 10.5 kHz +3.5.
  - Pop: bass shelf +5, mud cut 250 Hz -3, air 12 kHz +2.5.
  - Rock: bass shelf +3.5, mud cut 300 Hz -3.5, bite 3 kHz +2.5, sparkle 10 kHz +3.5.
  - Classical: bass -0.5, depth 40 Hz +1.5, mud cut 250 Hz -2.5, presence 2.5 kHz +2, air 12 kHz +2.5.
## 2.13.2

- Removed the "stuck in call quality" notification from 2.13.1. If music sounds like a phone call after a call, reconnect the headphones.
- **Bass detail is back, with a little less bass than 2.13.0.** Bass "detail" comes from a clean 200-300 Hz and the harmonics above the bass, so Movie's mud cut at 220 Hz is back to -3.5 dB, and the bass sits a bit under 2.13.0:
  - Movie: rumble 30 Hz +4 (2.13.0: +5), boom 70 Hz +2.5 (was +3), mud cut 220 Hz -3.5.
  - Pop: bass shelf +4.5 (was +5.5), deep bass 50 Hz +1.
  - Rock: bass shelf +3 (was +3.5), kick 60 Hz +2.

## 2.13.1

- **Talk mode resumes your music reliably** (phone and TV). Newer Android mutes apps that start playing from the background, so after talking, YouTube Music could show "playing" with no sound until you opened it. Talk mode now briefly takes over the audio, like a phone call or a navigation voice: the music app pauses itself and resumes itself when talk mode ends. If talk mode hits its time limit, the music is paused for good.
- **Tells you when music gets stuck in "call quality" after a call** (phone). Sometimes the headphones don't close their call audio after you hang up (their firmware ignores the phone's request), so music keeps playing in mono, phone-call quality. Android doesn't let apps fix this, so a notification tells you, and tapping it opens Bluetooth settings to reconnect them.
- **Less bass, more detail.** Strong deep bass for long sessions can feel tiring or even make you a bit queasy, especially with ANC on and the Energy Slider at full.
  - Movie: rumble 30 Hz +2.5 (was +5), boom 70 Hz +1 (was +3), mud cut 220 Hz -3, voices 1 kHz +1.5, dialogue 2.5 kHz +3.5, 8 kHz -2, air 10.5 kHz +3.
  - Pop: bass shelf +3 (was +5.5), deep bass 50 Hz +0.5 (was +1).
  - Rock: bass shelf +2.5 (was +3.5), kick 60 Hz +1.5 (was +2).

## 2.13.0

- **TV app for Android TV and Fire TV.** A small app made for the remote, for TVs on Android 11 or newer (like the Fire TV Stick 4K Max). It has talk mode (the headphone button works the same), noise control, the battery saver, stats and sync with the Mac. The EQ is always Movie, so there is no Auto EQ. Download `CMF-Talk-Mode-TV-x.y.z.apk`. It installs next to the phone app and updates itself from its own file.
- **The Mac syncs with several devices.** Pair your phone and your TV at the same time. The Mac passes settings, remembered EQ picks and stats between them, so every screen shows the total of all devices. History from each device is kept on the Mac. A phone that was already paired stays paired.
- Pairing on the Mac is now **Pair a device**. The Mac shows each paired device with its own sync state and Unpair button.
- Android shows its own device name on the Mac, like "Living room Fire TV".

## 2.12.0

- **Talk mode has a time limit.** If you stay in talk mode longer than the battery saver time, you most likely took the headphones off to talk. Talk mode ends, the music is paused (in "lower" mode it's paused first, then your volume is put back, so nothing keeps playing) and noise control turns Off. Your old noise mode comes back when you play something again.
- **The EQ choice no longer syncs** between phone and Mac, like noise control and Spatial Audio, so each can have its own sound. History, stats, remembered picks and the other settings still sync.

## 2.11.1

- **Much lighter on battery.**
  - Mac: when no window is open, the app used to wake the processor about 900 times a second. It's now about once a second, at 0 to 0.5% CPU. The closed window is removed instead of updating in the background, the menu's clock and animations only run while it's open, and the Dock icon only animates while audio plays.
  - Mac: which app is playing is checked every 6 seconds, the song name every 20 seconds or when the app changes, and animations and checks only run while needed.
  - Android: animations (logo, music bars, talk pulse, connecting dot) only run while they're visible and needed.
  - Both: the hearing dose is saved only when something happens (audio stops, the headphones disconnect, the day changes, the app quits) and at least every 15 minutes of listening.
- **Spatial Audio shows Off** until the headphones report their setting, instead of nothing selected.

## 2.11.0

- **Auto remembers your picks.** On the Now playing card, tap Movie, Pop, Rock or Classical to remember it for what's playing, by its name and its artist or channel. Episode numbers are ignored, so picking Movie on one Mr. Robot episode covers the whole series, in any app, browsers included. Tap again to forget. Your picks sync between the phone and the Mac.
- **The online genre lookup is gone.** Apple's search labels most Indian songs by language (Tamil, Bollywood), not style, so it couldn't tell rock from pop. Nothing is looked up online anymore. The Classical preset stays.
- **Mac reads what's playing in any app, including YouTube Music or a show in Zen.** macOS 15.4 and newer stopped sharing this with apps, so the Mac app bundles a small, reviewed, read-only part of the open-source [mediaremote-adapter](https://github.com/ungive/mediaremote-adapter) (BSD license, pinned version).
  - Safety: only the read part is built; the parts that control playback or start other programs are left out. It has no network access and writes no files. The app runs it with Apple's own `/usr/bin/perl`, fixed paths inside the app, no shell, an empty environment, a time limit and an output size limit. Details in `mac/vendor/mediaremote-adapter/README.md`.
- **Battery forecast: when to charge next.** Each noise mode (noise cancelling, Transparency, Off) gets its own drain rate learned from your history, blended with CMF's figures until there's enough data. Your real daily use over the last 14 days (counting days you don't use them) turns that into a next charge day, like "Next charge around Fri 13 Nov (in ~6 days)", next to the hours of listening left.
- **Mac:** the EQ buttons in the menu bar always highlight the current choice.

## 2.10.0

- **Battery time left.** Learned from your own history (how fast the battery drops while connected over the last week), shown like "About 29 h left · from your use". Uses CMF's figures (about 50 h with noise control on, 100 h off) until there's enough history.
- **Low battery reminder.** One notification when the headphones drop below 10%, again only after they've charged.
- **Hearing safety.** A weekly "sound dose" ring following the WHO guideline (80 dB for 40 hours a week; every 3 dB louder halves the safe time), with today's listening time and level. Phone and Mac add up through sync. A notice after 30 minutes of loud listening and when you pass the week's safe amount. Loudness is estimated from the volume, since the headphones can't measure it.
- **Classical preset.** Natural and open: clean low strings, clear soloists, soft violins and the air of the hall. Auto picks it when the genre lookup finds classical, opera or orchestral music.
- **Now playing on Mac shows up for browsers too.** For browsers like Zen the card shows the app and the EQ it picked.
- Both reminders have switches and sync between devices.
- **Mac:** the EQ picker always shows the current choice, also right after it changes on the phone.

## 2.9.0

- **EQ by song genre.** In Auto, each song is looked up on Apple's iTunes Search (only the title and artist are sent). Rock-type songs get Rock, everything else (Bollywood, Regional Indian, Pop, R&B...) gets Pop. Videos still get Movie. On by default, with a switch to turn it off; the setting syncs.
- **Now playing card** with bouncing music bars: the song, the artist, the app, the genre that was found and the EQ it picked, like "Bollywood → Pop EQ".
  - Android: works with YouTube Music, Spotify, JioSaavn and others (needs Notification access).
  - Mac: works with Apple Music and Spotify (macOS asks once), and with browsers like Zen when macOS shares the song.

## 2.8.0

- **8-band EQ, measured from Flat.** A listening test changed only bands 4 to 8 (with Nothing's own 3 bands at 0) and the change was clearly audible, so the headphones really do use all 8 bands. The presets are the bold 8-band versions:
  - Movie: big rumble and boom for the Energy Slider at full, with clear dialogue and detail
  - Pop: big bass shelf, vocals up front, softer "s" sounds, shimmer on top
  - Rock: punchy kick, crunchy guitars, bright cymbals
- **Flat instead of Stock.** Stock was the factory Pop preset, which already adds a lot of bass, so the presets were hard to judge against it. Now there is **Flat** (bass, mid and treble at 0), and every preset is measured from it. Earlier "no difference" results were mostly because Stock already adds a lot of bass.
- **New app icon** on Android and Mac: a frosted glass panel with a sound wave over soft violet glows. The Mac app now has an icon at all.
- **Animated logo on Android.** The new icon sits at the top of the Home screen, and its sound wave bounces while audio plays.
- **Live Dock icon on Mac.** While the app window is open, the sound wave in the Dock icon breathes gently, bounces when the Mac plays audio, and bounces faster while talking.
- **Mac:** clicking the app in Applications, Launchpad or the Dock while it runs now opens its window.

## 2.7.2

- **Presets with real character.** A listening test confirmed the headphones apply all 8 EQ bands, but the presets were too alike to tell apart. Now each one stands out: Movie has much deeper rumble and boom with clear dialogue, Pop has a big warm bass shelf with vocals up front and sparkle on top, and Rock has guitar crunch, a punchy kick and bright cymbals.

## 2.7.1

- **See the EQ.** Each preset now shows its curve with a soft shadow under it, a dot on every band, and the frequency and value of all 8 bands. Small curves of Movie, Pop and Rock sit side by side so you can compare them, and tapping one switches to it. On Mac, hover a dot to see its value.
- **EQ in the Mac menu bar**, with the curve, next to noise control and spatial audio.

## 2.7.0

- **Sync between your phone and Mac.** History, stats and every setting (talk mode, volume, lower or pause, battery saver and its wait time, EQ mode and music preset, auto-update) sync over your Wi-Fi. Nothing goes to the internet, and everything is encrypted.
  - Pair once: click **Pair a phone** on the Mac and type the 6-digit code on the phone.
  - While both are on the same Wi-Fi, changes go across within seconds. Anything that piled up while apart goes across as soon as they meet again.
  - Each side knows exactly what the other has, and Settings shows it: "Everything is synced", or what is still waiting, like "34 history events and 2 settings waiting to sync".
  - Charts and stats show both devices together. Time when both were connected to the headphones counts once.
  - For settings changed on both sides, the newest change wins. Resetting stats resets both.
- The CSV export has a new "device" column.

## 2.6.3

- **New EQ tuning, louder and fuller.** All presets now play at the same level as the factory sound. Earlier versions turned the volume down to leave headroom, which made them sound quieter and thinner than stock. The factory presets and the Energy Slider boost bass a lot with no volume drop, so the headphones handle it fine.
- **Movie** is built for the Energy Slider at full bass. Big rumble and boom for fights and explosions. Dialogue, faint sounds and small details like clinking glass or a train's rattle stay clear.
- **Pop** has a big bass shelf like the factory Pop, with vocals clearly in front and no harsh "s" sounds. Tuned for English, Hindi and Malayalam songs.
- **Rock** has weighty kick and bass guitar, less mud, vocals that cut through, and smoother cymbals.
- **Android updater:** shows the real reason when an update fails, offers the download page as a backup, and falls back to github.com if api.github.com can't be reached.

## 2.6.2

- Pop louder with fuller bass, Movie keeps more boom. (Test build, replaced by 2.6.3.)

## 2.6.1

- **Android:** the notification shows the EQ in use, like "EQ Auto (Movie)".

## 2.6.0

- **EQ with 8 bands.** Movie, Pop and Rock presets tuned for these headphones, plus Stock (the factory sound). The headphones take up to 8 EQ filters, so each preset fixes problems one by one instead of using plain bass, mid and treble.
- **Auto EQ.** Picks Movie when you watch something and your music preset (Pop or Rock) when you listen. Shows what it picked, like "Auto (Movie)". On Android it can see which app is playing if you allow Notification access. On Mac it needs no permission.
- **Updates itself.** Both apps check GitHub Releases and install new versions.
- **Full Mac app.** The menu bar keeps quick controls (talk, noise control, spatial audio, battery saver). The full window has Home, Sound, Activity and Settings.
- **Talk mode can pause music** instead of lowering it.

## 2.4.0

- **Connect button** when the headphones aren't connected.

## 2.3.0 and 2.3.1

- **Headphone history:** time per day, a 24 hour noise mode strip and a battery chart. Kept forever. Export as CSV on Android.
- **Android:** fixed "Playing" staying on after music paused.

## 2.2.0

- **New design** on Android and Mac, with tabs on Android.
- **Battery saver:** pick the wait time (5 to 60 minutes) and see a live countdown.
- **Usage stats:** talk count, talk time, how often the saver turned ANC off.
- Spatial Audio mode 3 is named Cinema.

## 2.1.0

- **Battery saver:** turns noise control off after 10 minutes with nothing playing and brings it back when audio starts.

## 2.0.0

- **New Android app** with noise control (including ANC levels), Spatial Audio and talk mode.

## 1.1.0

- First public version: one-press talk mode on Android and Mac.
