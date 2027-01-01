<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="Clyro app icon" width="112" />

  <h1>CLYRO</h1>
  <p><strong>Weather, with clarity.</strong></p>
  <p>A native Android weather experience designed to make the atmosphere a little easier to understand.</p>

  <p>
    <img src="https://img.shields.io/badge/Kotlin-18588A?style=for-the-badge&logo=kotlin&logoColor=white" alt="Kotlin" />
    <img src="https://img.shields.io/badge/Jetpack_Compose-214363?style=for-the-badge&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
    <img src="https://img.shields.io/badge/Android-176347?style=for-the-badge&logo=android&logoColor=white" alt="Android" />
  </p>
</div>

<br />

---

## The weather, in perspective

<img align="right" src="app/src/main/res/drawable-nodpi/weatherartwork.webp" width="190" alt="Clyro sun and cloud illustration" />

Clyro brings weather forecasts, atmospheric measurements and air quality together through a calm, expressive interface.

Soft blue tones, the Inter typeface and purposeful data visualizations make complex information feel approachable — from a quick glance at the temperature to a deeper look at the air around you.

Light and dark palettes follow the system appearance, keeping the experience cohesive at any hour.

<br clear="right" />

## The experience

<table>
  <tr>
    <td width="33%" valign="top">
      <h3>☀️ Now</h3>
      <p>Current conditions, feels-like temperature, daily highs and lows, humidity, wind, UV, pressure, visibility and sunset.</p>
    </td>
    <td width="33%" valign="top">
      <h3>🌧️ Forecast</h3>
      <p>Hourly and daily outlooks, temperature curves, precipitation probabilities and detailed hourly conditions.</p>
    </td>
    <td width="33%" valign="top">
      <h3>🌿 Air quality</h3>
      <p>US EPA air quality categories alongside fine particles and atmospheric pollutants: PM₂.₅, PM₁₀, CO, NO₂, O₃ and SO₂.</p>
    </td>
  </tr>
</table>

## Under the surface

Clyro is written in Kotlin using declarative Compose UI, reactive state and a layered repository architecture.

| | Technology | Purpose |
| :--- | :--- | :--- |
| **Interface** | Jetpack Compose · Material 3 | Native, themed UI and reusable components |
| **State** | ViewModel · Coroutines · StateFlow | Lifecycle-aware, reactive UI state |
| **Dependency injection** | Koin | Dependency wiring and repository abstraction |
| **Networking** | Retrofit · Gson · Kotlinx Serialization | API access and data decoding |
| **Visualization** | Vico | Temperature charts and weather trends |

```mermaid
flowchart LR
    A["Compose UI"] <--> B["ViewModel / StateFlow"]
    B --> C["Forecast Repository"]
    C --> D["Data implementation"]
```

## Run locally

Clone the repository and open it in Android Studio.

```bash
git clone --branch develop https://github.com/mmdpuff/CLYRO.git
cd CLYRO
```

Sync the Gradle project with the configured SDK (37.1) and JDK toolchain (25), then run the app on an emulator or Android device.

Bundled sample weather data is used by the default repository configuration, so an API key is not needed to explore the interface.

---

<div align="center">
  <img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.webp" alt="" width="36" />
  <br />
  <sub>Designed &amp; built by <a href="https://github.com/mmdpuff">Mohammad M. Aghaei</a></sub>
  <br />
  <sub>CLYRO · Weather, with clarity.</sub>
</div>
