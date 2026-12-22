[app]
title = ZND Hızlı Okuma
package.name = hizliokuma
package.domain = org.znd
source.dir = .
source.include_exts = py,html,js,png
source.exclude_dirs = java,.github,bin
version = 26.27.1

requirements = python3,kivy==2.3.0,pyjnius,android

icon.filename = %(source.dir)s/icon.png
presplash.filename = %(source.dir)s/icon.png
android.presplash_color = #FFFFFF
orientation = portrait
fullscreen = 0

android.permissions = INTERNET
android.api = 34
android.minapi = 24
android.ndk = 25b
android.archs = arm64-v8a,armeabi-v7a
android.accept_sdk_license = True
android.add_src = java
p4a.branch = v2024.01.21

[buildozer]
log_level = 2
warn_on_root = 0
