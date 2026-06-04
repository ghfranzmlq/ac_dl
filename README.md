# Minimal Icon Pack Example

A clean, minimal custom icon pack for Android launchers (Nova Launcher, Apex, etc.) built **without** third-party libraries like CandyBar or Blueprint.

## Features
- Pure XML-based icon pack (standard approach)
- Vector drawable icons
- Basic icon back / mask support
- Ready to install and test

## How to Install

1. Build and install the APK on your device
2. Open **Nova Launcher** (or your launcher)
3. Go to **Nova Settings → Look & Feel → Icon Theme**
4. Select **"Minimal Icon Pack"**

## Structure
```
res/
├── drawable/
│   ├── ic_whatsapp.xml
│   ├── ic_instagram.xml
│   ├── ic_settings.xml
│   └── ic_phone.xml
└── xml/
└── icon_pack.xml     ← Main icon mapping file

```

## Adding More Icons

To add new icons:
1. Add a new vector drawable in `/res/drawable/`
2. Add a line in `res/xml/icon_pack.xml`:

```xml
<item component="ComponentInfo{com.your.app/your.Activity}" 
    drawable="your_icon_name" />

```
Supported Launchers

- Nova Launcher
- Apex Launcher
- GO Launcher
- ADW Launcher