.PHONY: setup build clean

setup:
	./gradlew wrapper --gradle-version 8.7

build:
	./gradlew assembleDebug

clean:
	./gradlew clean
