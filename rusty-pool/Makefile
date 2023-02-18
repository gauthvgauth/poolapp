bindgen-kotlin:
	uniffi-bindgen generate src/rustypool.udl --language kotlin -o ../android/app/src/main/java
	sed -i '' 's/return "uniffi_Rustypool"/return "rustypool"/' ../android/app/src/main/java/uniffi/Rustypool/Rustypool.kt

android:
	cd ../android && ./gradlew cargoBuild --info

local:
	make bindgen-kotlin
	cargo build
