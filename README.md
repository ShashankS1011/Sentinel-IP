<div align="center">

# Sentinel-IP

### *Cybersecurity Threat Intelligence & AbuseIPDB Audit Tool for Android*

[![Release](https://img.shields.io/github/v/release/ShashankS1011/Sentinel-IP?color=FF2B4A&style=for-the-badge&logo=github)](https://github.com/ShashankS1011/Sentinel-IP/releases/latest)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Android](https://img.shields.io/badge/Android-API%2024%2B-3DDC84?style=for-the-badge&logo=android&logoColor=white)](https://developer.android.com)
[![Compose](https://img.shields.io/badge/Jetpack%20Compose-Material3-4285F4?style=for-the-badge&logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![CodeQL](https://img.shields.io/github/actions/workflow/status/ShashankS1011/Sentinel-IP/codeql.yml?branch=main&label=CodeQL&style=for-the-badge&logo=github)](https://github.com/ShashankS1011/Sentinel-IP/actions/workflows/codeql.yml)
[![License](https://img.shields.io/badge/License-MIT-red.svg?style=for-the-badge)](LICENSE)

<br/>

[![Download APK](https://img.shields.io/badge/DOWNLOAD_SENTINEL--IP_RELEASE_APK-FF2B4A?style=for-the-badge&logo=android&logoColor=white)](https://github.com/ShashankS1011/Sentinel-IP/releases/latest)

*Audit IPv4/IPv6 threats, inspect active network ports, monitor live global attack heatmaps, generate SIEM payloads, export executive PDF incident briefings, and report malicious actors directly from your Android device.*

---

</div>

## 📌 Overview

**Sentinel-IP** is an enterprise-grade mobile threat intelligence application engineered in **100% Kotlin** and **Jetpack Compose Material 3** with a pure dark security cyberpunk theme. Powered by the **AbuseIPDB API v2**, Sentinel-IP equips cybersecurity researchers, sysadmins, SOC analysts, and security professionals with real-time threat intelligence to audit IP addresses, run active port/SSL diagnostics, monitor global attack feeds, inspect CIDR subnets, parse server logs, and generate SIEM-compliant incident reports directly on Android.

---

## 🚀 Key Feature Highlights

### 🔍 **1. Threat Intelligence Audit & Active Network Probing**
* **Animated Threat Gauge**: Visual confidence score meter (🟢 Safe 0-24%, 🟡 Suspicious 25-74%, 🔴 Critical 75-100%).
* **Domain Auto-Resolver**: Enter domain names (e.g. `badhost.ru`) to automatically resolve hostnames to IP addresses.
* **"My Public IP" Self-Audit Card**: Instant 1-tap self-audit to verify if your device's public IP address has been flagged or compromised.
* **Active Port Inspector**: Probe ports **21 (FTP)**, **22 (SSH)**, **80 (HTTP)**, **443 (HTTPS)**, **3389 (RDP)**, and **8080 (Proxy)** in parallel coroutines with open/closed status badges.
* **Reverse DNS PTR Resolver**: Resolve reverse PTR hostnames (e.g. `mail.server.com`) for audited targets.
* **SSL/TLS Certificate Inspector**: Connect over HTTPS to inspect TLS certificates, validity bounds, and days until expiration.
* **Attack Category Distribution Bar Chart**: Custom Canvas horizontal bar chart calculating real-time attack vector percentages (SSH, DDoS, Port Scan, Web Spam).
* **Interactive GeoIP Map Pinpoint Dialog**: 2D Canvas map pinpoint dialog with target GPS grid, country flag emblem, city, region, and ISP.
* **Target Threat QR Code Generator**: Generate shareable QR codes containing target threat reference links.

### ⚖️ **2. A/B Node Threat Comparison Tool (`CompareScreen`)**
* Compare two IP addresses or hostnames side-by-side (Target Node A vs. Target Node B).
* Runs **concurrent parallel audits** to compare Abuse Confidence Scores, Geolocation, ISPs, Tor Exit status, and total reports in a dual-card comparison grid.

### 🌐 **3. Global Threat Radar & Live Attack Heatmap (`BlacklistScreen`)**
* **Canvas Threat Heatmap**: 2D World Heatmap displaying pulsing red radar circles over high-density attack hotspots.
* **Country Name & Short Code Auto-Mapper**: Type `INDIA`, `USA`, `GERMANY`, `JAPAN`, or `UK` — Sentinel-IP automatically converts country names and aliases to ISO 3166-1 alpha-2 codes.
* **Saved Radar Filter Presets**: 1-tap filter preset chips (*Critical ≥ 95%*, *Asian Attackers*).
* **UFW & iptables Firewall Exporter**: 1-tap button generating ready-to-run Linux bash firewall scripts (`ufw deny from <IP>`).

### 🕸️ **4. Subnet CIDR Scanner & Infection Ratio Visualizer (`SubnetScreen`)**
* Scan CIDR network ranges (e.g. `118.25.6.0/24`).
* **Infection Ratio Visualizer**: Progress bar showing percentage of infected hosts and network address space (`minAddress` ➡️ `maxAddress`).

### 📋 **5. Bulk Log Parser & File Picker Import (`BulkScannerScreen`)**
* **File Picker Import**: Pick `.txt` or `.log` files directly from phone storage using Android `ActivityResultContracts.GetContent`.
* Extract IPv4 addresses from raw server logs (SSH `auth.log`, Nginx `access.log`, firewall drop logs) and execute concurrent batch audits with CSV export.

### 📂 **6. SIEM & SOC Payload Exporter (`SiemExporter`)**
* Export threat findings in standard SIEM formats:
  * **STIX 2.1 Payload** (Structured Threat Information eXpression)
  * **CEF Payload** (Common Event Format for Splunk, ArcSight, QRadar)
  * **Raw JSON Payload**
  * **CSV Row Entry**
  * **Executive A4 PDF Incident Report** (`PdfReportGenerator`)

### 🚨 **7. IP Abuse Reporter (`ReportScreen`)**
* Report abusive IPs with multi-select threat categories and 1-tap quick comment templates (*"SSH Brute-Force attack detected on port 22"*, *"DDoS traffic flood targeting web server"*).

### 🔔 **8. Background Bookmark Threat Monitor & Notifications**
* Android `WorkManager` periodic background worker (`BookmarkThreatWorker`) checking bookmarked targets and sending system push notifications for critical threat score spikes (≥ 75%).

### 🔐 **9. Security, Biometrics & Privacy Protection**
* **Biometric Security Lock**: Fingerprint and Face Unlock authentication using `BiometricLockHelper` bound to Android KeyStore `CryptoObject`.
* **Zero-Trace Incognito Mode**: Option in Settings to disable search history logging and Room database caching.
* **App Screenshot Protection (`FLAG_SECURE`)**: Enforces `WindowManager.LayoutParams.FLAG_SECURE` to block screenshots and screen recordings.
* **Encrypted Backup & Restore**: Export and import bookmarked target IPs and search history as an encrypted `.json` backup.

### 📱 **10. Android System Integration & UX Polish**
* **Control Center Quick Settings Tile**: Quick Settings tile in Android notification shade (`QuickScanTileService`) for 1-tap scanning.
* **App Launcher Shortcuts**: Long-press app icon shortcuts for "Audit IP" and "Global Radar".
* **In-App Threat Glossary & Changelog**: Interactive Cybersecurity Glossary and version release history in Settings.
* **Multi-Language Localization**: String translation support for English, Spanish (`es`), German (`de`), and French (`fr`).

---

## 🛠️ Tech Stack & Architecture

* **Language**: 100% Kotlin 2.2
* **UI Framework**: Jetpack Compose + Material 3 + Material Extended Icons
* **Networking**: Retrofit 2 + OkHttp 4 + Gson Converter
* **State Management**: MVVM Architecture + Kotlin Coroutines & `StateFlow`
* **Persistence**: Room Database (`SentinelDatabase`) + Jetpack DataStore Preferences
* **Background Processing**: Android `WorkManager`
* **Security & Auth**: Android KeyStore + AndroidX BiometricPrompt + `FLAG_SECURE`
* **Testing**: JUnit 4 + Coroutines Test + Compose UI Test Harness (21/21 Unit Tests Passed)
* **CI/CD**: GitHub Actions Automated Build, Test & CodeQL Static Analysis Workflows

---

## 🔒 Security Policy

Please read [SECURITY.md](SECURITY.md) for details on reporting security vulnerabilities.

---

## 📄 License

Distributed under the MIT License. See [`LICENSE`](LICENSE) for details.

---

<div align="center">
  <sub>Created & engineered with Kotlin for Cybersecurity Professionals by <a href="https://github.com/ShashankS1011">Shashank (@ShashankS1011)</a>. <i>There's no place like 127.0.0.1!</i></sub>
</div>
