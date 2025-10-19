# FM-Radio-Station-using-Raspberry-Pi-Java
🧠 Project Overview

This project demonstrates how to build a real-time FM Radio Station using a Raspberry Pi and Java.
It allows users to broadcast an audio file over a selected FM frequency (e.g., 100.0 MHz) and receive it on any standard FM radio receiver nearby.

The project combines hardware control, Java automation, and the open-source tool pi_fm_rds to transmit audio signals.

⚙️ Key Features

✅ Transmits a .wav audio file as FM radio.
✅ Fully automated using a Java program.
✅ Adjustable frequency (e.g., 87.5 – 108.0 MHz).
✅ Simple to set up — works on Raspberry Pi 3/4/Zero.
✅ Uses GPIO pin 4 as the transmitting antenna output.

🧩 Hardware Requirements
Component	Description
Raspberry Pi	Model 3, 4, or Zero W
Power Supply	5 V, 2 A minimum
Antenna Wire	~20 cm jumper wire connected to GPIO 4
Micro SD Card	16 GB + with Raspberry Pi OS
Audio File	.wav format (replace audio_sample.wav)
🧰 Software Requirements

Raspberry Pi OS (Bullseye or later)

Java JDK 17+

Git (for cloning pi_fm_rds)

pi_fm_rds tool — handles FM signal generation

🧱 Project Structure
FM_Radio_Station_Project/
│
├── FMTransmitter.java     → Java program controlling transmission
├── play_audio.sh          → Shell script for quick broadcast
├── audio_sample.wav       → Sample placeholder audio file
└── README.txt             → Documentation and setup guide

🚀 Step-by-Step Installation Guide
1️⃣ Update and Install Dependencies
sudo apt update
sudo apt install default-jdk git build-essential

2️⃣ Clone and Build the FM Transmitter Tool
git clone https://github.com/ChristopheJacquet/PiFmRds.git
cd PiFmRds
make


After successful compilation, you should have an executable named pi_fm_rds inside the directory.

3️⃣ Add Project Files

Copy the following files into the same directory as pi_fm_rds:

FMTransmitter.java

play_audio.sh

audio_sample.wav

4️⃣ Compile the Java Program
javac FMTransmitter.java

5️⃣ Run the Program

Run the FM transmission process (requires root access):

sudo java FMTransmitter


When prompted, press ENTER to stop transmission.

6️⃣ Test Your Broadcast

Attach a 20 cm wire to GPIO 4 — this acts as the antenna.

Tune any nearby FM radio to the configured frequency (default: 100.0 MHz).

You should hear your broadcasted audio!

⚡ Troubleshooting
Issue	Possible Cause	Solution
No audio	Wrong GPIO or antenna missing	Ensure GPIO 4 wire is connected properly
“Permission denied”	Missing sudo privilege	Run Java command with sudo
Static/noise	Weak antenna or unsupported frequency	Try another wire length or frequency (e.g., 99.9 MHz)
“Command not found”	pi_fm_rds not compiled	Run make again inside PiFmRds folder
🧮 Customization

Change Frequency:
Edit in FMTransmitter.java

String frequency = "99.9"; // MHz


Change Audio File:
Replace audio_sample.wav with any .wav file and update the filename in the code if needed.

Quick Broadcast (without Java):

chmod +x play_audio.sh
./play_audio.sh

🧑‍💻 Technical Notes

Transmission range depends on wire length and environment (typically 5–15 m).

Broadcasting on public FM frequencies may require local regulatory approval.

This project is for educational and hobby purposes only.
