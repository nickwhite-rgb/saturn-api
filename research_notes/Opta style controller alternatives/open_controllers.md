# Open / Arduino / ESP32 / Raspberry Pi industrial controllers that compete with the Arduino Opta (researched 26 December 2026)

## How far these notes can be trusted, and the Opta baseline

### Takeaway
The Opta is a strong baseline: cULus, ENEC, CE, IP20, -20 to +50 C, 8 inputs (digital or 0-10 V), 4 x 10 A relays. No RCM evidence was found for it or for any other product here.

### Cited Findings
Method limits: the Opta datasheet was read directly (a reseller-hosted copy dated 07/03/2025). Almost everything else comes from web search summaries of the linked pages, because direct fetches to docs.arduino.cc, core-electronics.com.au, www.industrialshields.com, www.controllino.com and revolutionpi.com were blocked by this session's network settings.

- Three variants. Lite (AFX00003): Ethernet, USB-C. RS485 (AFX00001): adds RS-485. WiFi (AFX00002): adds RS-485, 2.4 GHz Wi-Fi and BLE. — [Opta datasheet](https://robu-prod-media.s3.ap-south-1.amazonaws.com/uploads/2024/08/AFX00001-AFX00002-AFX00003-ARDUINO-Opta-Datasheet.pdf)
- STM32H747XI dual core (M7 480 MHz + M4 240 MHz), 2 MB flash, 1 MB RAM; 12-24 VDC supply; 8 inputs (digital 0-24 V or analog 0-10 V, accuracy +/-5%); 4 NO relays 10 A 250 VAC (external fuse required); Modbus TCP and RTU. No native 4-20 mA input or analog output on the base unit. — [same datasheet](https://robu-prod-media.s3.ap-south-1.amazonaws.com/uploads/2024/08/AFX00001-AFX00002-AFX00003-ARDUINO-Opta-Datasheet.pdf)
- IP20, -20 to +50 C. Certifications: cULus (UL 61010-2-201), ENEC, CE, CB, UKCA, FCC; IC on WiFi only. RCM is not listed. — [same datasheet](https://robu-prod-media.s3.ap-south-1.amazonaws.com/uploads/2024/08/AFX00001-AFX00002-AFX00003-ARDUINO-Opta-Datasheet.pdf)
- Programming: Arduino sketches or IEC 61131-3 (Arduino PLC IDE, graphical). — [same datasheet](https://robu-prod-media.s3.ap-south-1.amazonaws.com/uploads/2024/08/AFX00001-AFX00002-AFX00003-ARDUINO-Opta-Datasheet.pdf)
- Up to 5 expansion modules. — [same datasheet](https://robu-prod-media.s3.ap-south-1.amazonaws.com/uploads/2024/08/AFX00001-AFX00002-AFX00003-ARDUINO-Opta-Datasheet.pdf)
- Expansions: D1608E (16 inputs, 8 relays 6 A) A$284.95 inc GST at [Core Electronics](https://core-electronics.com.au/arduino-pro-opta-ext-d1608e.html), A$248.16 at [Pakronics](https://www.pakronics.com.au/collections/arduino-1). A0602 analog (0-10 V, 0/4-20 mA, PT100 inputs; 2 analog outputs) A$394.95 inc GST at [Core Electronics](https://core-electronics.com.au/arduino-pro-opta-ext-a0602.html).
- Base unit list prices seen: US$151 (Lite), US$166 (RS485), US$199 (WiFi) on the [Arduino US store](https://store-usa.arduino.cc/pages/opta). Product is still listed for sale by [Core Electronics](https://core-electronics.com.au/arduino-opta-wifi.html).
- Command line: forum users compile with arduino-cli using FQBN `arduino:mbed_opta:opta`. — [Arduino forum](https://forum.arduino.cc/t/arduino-opta-ota-error-during-upload/1135425)
- OTA: via Arduino Cloud (`arduino-cloud-cli ota upload` takes a device ID and .bin) — [arduino-cloud-cli](https://github.com/arduino/arduino-cloud-cli); self-hosted over Ethernet or Wi-Fi via the community [OptaLinker library](https://github.com/JcDenis/OptaLinker); USB-stick update via [OptaUSBUpdate](https://github.com/dndg/OptaUSBUpdate). Forum threads report OTA failures fixed by updating the bootloader and formatting QSPI — [forum](https://forum.arduino.cc/t/arduino-opta-ota-error-during-upload/1135425?page=2).
- Finder sells the same hardware as Finder OPTA 8A.04 (UL file E528578); Finder states it is not safety rated. — [Finder FAQ](https://cdn.findernet.com/app/uploads/FAQ-FOCUS-OPTA-EN.pdf), [user guide copy](https://manuals.plus/m/452258009391289100554078c919d30944c3f869bb97d46125d32bf63907942b)

### Inferences
- Claude can program an Opta entirely from text files with arduino-cli. Remote update without a cloud subscription is possible but relies on community libraries or self-built code.

### Gaps
- No RCM statement found. A newer datasheet revision (reported as 30/07/2026) was not read. AUD price for the base units was not captured.

## Candidate controllers: hardware, I/O, comms, ratings, price, availability

### Takeaway
The closest like-for-like rivals are Industrial Shields ESP32 PLC, Controllino, NORVI and (Linux class) Revolution Pi and Sfera Labs. KinCony, Waveshare and M5Stack are cheap relay boards with little certification evidence.

### Cited Findings
Industrial Shields ESP32 PLC (Spain)
- ESP32; DIN rail; 12-24 VDC; IP20; Ethernet, Wi-Fi, BLE, RS-485; optional CAN, LoRa, 4G. — [38R page](https://www.industrialshields.com/shop/esp32-plc-38r-2906)
- Operating ambient 0 to 60 C. — [docs](https://docs.industrialshields.com/esp32plc/)
- 38AR: 19 inputs (10 analog 0-10 V), 19 outputs (8 relays, 6 PWM/analog). No native 4-20 mA found. — [38AR page](https://www.industrialshields.com/shop/esp32-plc-38ar-2910)
- Prices (listings may be 1-2 years old): PLC 14 CORE EUR 129; 21 FLEX EUR 250.03; 19R EUR 261.70; 38AR EUR 330.03; 38R EUR 341.70; 57R EUR 409-421.70. — [ESP32 PLC family](https://www.industrialshields.com/llm-esp32-industrial-controller), [57R](https://www.industrialshields.com/shop/esp32-plc-57r-2908)

Controllino (Austria/Germany shop)
- MAXI: ATmega2560 16 MHz (not ESP32), 10 relays 6 A, 10-12 analog/digital inputs (sources differ), Ethernet (W5100), RS-485 on MAXI and MEGA, RTC. — [library README](https://github.com/CONTROLLINO-PLC/CONTROLLINO_Library/blob/master/README.md), [shop](https://www.controllino.shop/en/p/controllino-maxi)
- 0 to 55 C; indoor use. Standards listed: EN 61010-1, EN 61010-2-201, EN 61131-2. — [MAXI Automation datasheet](https://www.controllino.com/wp-content/uploads/2023/05/CONTROLLINO_MAXI_AUTOMATION_Datasheet.pdf)
- MINI pure EUR 149; MAXI EUR 259; MEGA EUR 329 (excl VAT; MEGA page is years old). — [shop](https://www.controllino.shop/en/c/models), [MEGA](https://www.controllino.com/product/controllino-mega/)
- Still listed; shop stock indicators contradict each other; no end-of-life notice found. — [shop](https://www.controllino.shop/en/p/controllino-maxi)

NORVI (Sri Lanka)
- ESP32 / ESP32-S3 DIN controllers; variants with relays, 0-10 V or 4-20 mA inputs (e.g. AE06E). — [AE06E datasheet](https://cdn.shopify.com/s/files/1/1913/0443/files/AE06E-Datasheet-V1.pdf)
- NORVI X modular ESP32-S3: controller US$79-101, CPU from US$23, AI4 4-20 mA module US$33, relay modules US$28-57 (pages disagree). — [NORVI X](https://norvi.io/norvi-x/), [product](https://norvi.io/products/norvi-x-industrial-iot-controller/)
- NORVI-IIOT-AE03 (8 DI) EUR 84.95 incl VAT. — [CartFT](https://www.cartft.com/catalog/il/2784)
- Temperature claims conflict: -40 to +85, -20 to +70, -10 to +85 C. — [CPU datasheet](https://norvi.io/docs/norvi-x-cpu-esps3-x1-datasheet/), [ESP32 PLC page](https://norvi.io/esp32-plc-norvi/)

Kunbus Revolution Pi (Germany)
- Connect 5: Raspberry Pi CM5, DIN rail, IP20, -25 to +60 C (max does not apply at full load), TPM 2.0. — [datasheet](https://revolutionpi.com/fileadmin/downloads/datasheets/Datasheet_RevPi-Connect-5.pdf)
- I/O via add-on modules: DIO (14 DI, 14 DO) EUR 209; AIO (4 analog in, 2 analog out, 2 RTD) EUR 338; RO (4 relays) EUR 163, excl tax (other pages show lower figures). — [price list](https://revolutionpi.com/en/ordering/overview-products-and-prices)
- Connect 5 from about EUR 536 excl tax (reseller); US$788-967 at [DigiKey](https://www.digikey.com.mx/en/product-highlight/k/kunbus/revpi-connect-5). RevPi Connect SE is stocked in Australia by [Core Electronics](https://core-electronics.com.au/revpi-connect-se-8gb.html).

Sfera Labs (Italy)
- Iono Pi (Raspberry Pi I/O) from US$268.80; Iono RP (RP2040: 4 relays 6 A 250 V, 4 inputs digital / 0-30 V / 0-20 mA) from US$177.60; Iono RP D16 (16 digital I/O only, -20 to +60 C); Strato Pi CM v3 from US$213.60. — [Iono RP](https://sferalabs.cc/product/iono-rp/), [Iono RP D16](https://sferalabs.cc/product/iono-rp-d16/), [shop](https://sferalabs.cc/shop/)
- Strato Pi CM: -20 to +50 C as UL evaluated (-20 to +60 C extended, not UL evaluated). — [Strato Pi CM](https://sferalabs.cc/product/strato-pi-cm/)

Seeed Studio
- EdgeBox-ESP-100: ESP32-S3 class with Wi-Fi, BLE, 4G, Ethernet, CAN, RS485, DIO, analog in 0-20 mA (0-10 V optional), analog out 0-5 V; about US$147-217 / EUR 154-170; no relays mentioned. — [RobotShop](https://www.robotshop.com/products/edgebox-esp-100-industrial-edge-controller-wifi-ble-4g-lte-dio-aio-ethernet-can-rs485), [OpenELAB](https://openelab.com/products/seeed-studio-edgebox-esp-100); listed by an Australian shop, [iot-store](https://iot-store.com.au/products/edgebox-esp-100-edge-controller)
- reComputer R1100 (Raspberry Pi CM4 gateway/controller), DIN rail. R1113-10 about EUR 259; one reseller page marks it end-of-life. — [wiki](https://wiki.seeedstudio.com/recomputer_r1100_intro/), [OpenELAB](https://openelab.com/products/seeed-studio-recomputer-r1113-10)

KinCony (China)
- ESP32 / ESP32-S3 relay boards: A4 US$35, A6 US$50, A8v3 US$80, A16 US$75, A16v3 US$60. A16/A16v3: analog 0-5 V, Ethernet; no 4-20 mA confirmed. ESPHome device pages exist. — [shop](https://shop.kincony.com/collections/kc868-ax), [ESPHome A16](https://devices.esphome.io/devices/kincony-kc868-a16/)

Waveshare (China)
- ESP32-S3-ETH-8DI-8RO: 8 relays (10 A 250 VAC), 8 DI, isolated RS485 (CAN variant), Ethernet (PoE variant), 7-36 V; about US$66-94. RP2350 sibling exists. — [product](https://www.waveshare.com/esp32-s3-eth-8di-8ro.htm), [AliExpress](https://www.aliexpress.com/item/1005011795824615.html)

M5Stack StamPLC
- ESP32-S3 (StampS3); 0 to 40 C; US$42.90. — [M5Stack shop](https://shop.m5stack.com/products/m5stamp-plc-controller-with-m5stamps3)

Also found
- ERQOS EQSP32: ESP32-S3 DIN PLC, 16 configurable I/O, Ethernet, RS485, CAN, Wi-Fi/BLE; CE claimed. — [product](https://erqos.com/product/eqsp32ce/), [datasheet](https://erqos.com/resources/eqsp32x-industrial-iot-controller/)

### Inferences
- For 0-10 V plus 4-20 mA plus relays in one build, the likely options are Opta + A0602, NORVI (AE06 or X modules), RevPi + AIO + RO, or Iono RP (0-20 mA covers 4-20 mA).
- A controller relay should drive a contactor, not a pump motor directly.

### Gaps
- IP ratings were not confirmed for NORVI, Controllino, Sfera, Seeed, KinCony, Waveshare or M5Stack. None of the candidates was found with a weatherproof (IP65) rating for the controller body, so outdoor farm installs would need an enclosure (the reTerminal DM HMI has an IP65 front only; [datasheet](https://files.seeedstudio.com/wiki/reTerminalDM/reTerminalDM_datasheet.pdf)).
- Australian distributors and AUD prices were mostly not checked.
- OpenPLC-compatible hardware: no official hardware list was found (see next section).

## Programming: languages, command-line toolchain, remote/OTA updates

### Takeaway
Every ESP32, Raspberry Pi and Arduino-class candidate can be programmed from text files; ESP32 boards (with ESPHome or PlatformIO) and Linux units (RevPi, Strato/Iono Pi) have the easiest remote update paths. The AVR-based Controllino is the weakest for OTA.

### Cited Findings
- ESPHome: `esphome run` / `esphome upload --device <ip>` compiles and pushes firmware over the network from the command line, with OTA password support. — [ESPHome CLI](https://esphome.io/guides/cli/)
- PlatformIO: ESP32 network upload with `upload_protocol = espota`. — [PlatformIO docs](https://docs.platformio.org/en/latest/platforms/espressif32.html)
- Industrial Shields: Arduino IDE 2, Arduino CLI and PlatformIO are listed; Wi-Fi and Ethernet OTA guides exist. Every later firmware must include the OTA code or a serial connection is needed to recover. — [software page](https://www.industrialshields.com/software-to-program-industrial-shields-products), [remote programming](https://docs.industrialshields.com/esp32plc/esp32-plc-remote-programming/)
- Controllino: Arduino library on GitHub. No OTA documentation found. — [library](https://github.com/CONTROLLINO-PLC/CONTROLLINO_Library)
- NORVI: OTA over Wi-Fi or Ethernet claimed; ESPHome device pages exist. — [NORVI](https://norvi.io/esp32-plc-norvi/), [ESPHome](https://devices.esphome.io/devices/Norvi-IIOT-AE02-I/)
- RevPi: Python via the piControl driver (/dev/piControl0) and RevPiModIO2, shipped in RevPi OS; I/O names come from the PiCtory configuration tool. — [Python tutorial](https://revolutionpi.com/en/tutorial/python)
- Waveshare ESP32-S3-ETH-8DI-8RO: wiki documents Arduino IDE; vendor OTA not documented. — [wiki](https://www.waveshare.com/wiki/ESP32-S3-ETH-8DI-8RO)
- OpenPLC Runtime v4: headless, runs on x86_64/ARM Linux; programs are uploaded by OpenPLC Editor over HTTPS (/api/upload-file, JWT). No official CLI uploader found. — [repo](https://github.com/autonomy-logic/openplc-runtime)

### Inferences
- RevPi and Strato/Iono Pi run Linux, so an agent could edit files and deploy over SSH (through a VPN for customer sites). SSH was not confirmed from a source in this research.
- Waveshare, KinCony, M5Stack, NORVI, EdgeBox and EQSP32 are ordinary ESP32 targets, so arduino-cli / PlatformIO OTA should work if the firmware includes it. ESPHome support per board needs checking.
- OpenPLC is a poor fit for an agent-driven text workflow unless someone builds against the upload API.
- For customer sites, require: signed or password-protected OTA, automatic rollback, and outputs that fail safe during an update. None of the vendor material reviewed guarantees these.

### Gaps
- OTA over 4G, fleet management and rollback behaviour were not verified for any product.

## Certifications (CE, UL, RCM) and industrial vs hobby grade

### Takeaway
Third-party safety listings were found for Opta/Finder (cULus, ENEC), Revolution Pi (UL), Strato Pi CM (UL) and some Industrial Shields Arduino models (ETL). RCM could not be verified for any product.

### Cited Findings
- RevPi Connect range: UL file E494534; CE, UKCA; supply from Class 2/SELV only. EMI tests to EN 61131-2 / IEC 61000-6-2. — [Connect 5 datasheet](https://revolutionpi.com/fileadmin/downloads/datasheets/Datasheet_RevPi-Connect-5.pdf), [Core Electronics](https://core-electronics.com.au/revpi-connect-se-8gb.html)
- Strato Pi CM / CM Duo: UL 61010-1 listed, file E526642. Iono models: CE, FCC, IC only; no UL shown. — [Sfera blog](https://sferalabs.cc/blog/strato-pi-cm-is-now-ul-listed-industrial-raspberry-pi-certified-for-north-america/), [Iono Pi](https://sferalabs.cc/product/iono-pi/)
- Industrial Shields ESP32 PLC: CE, RoHS (UKCA on some); no UL listing found for ESP32 models. ETL is claimed for M-Duino 21/42/58 (Arduino Mega class); a distributor says UL/CSA, which conflicts. — [company page](https://www.industrialshields.com/llm-about), [Newark](https://www.newark.com/industrial-shields/is-mduino-42/plc-m-duino-42-analog-digital/dp/80AH9620)
- Controllino: company says it follows CE, UL, IEC 61131; no cULus file number found. — [controllino.com](https://www.controllino.com/)
- NORVI: CE/RoHS (FCC on some pages); XN "CE testing in progress"; no UL. — [NORVI](https://norvi.io/products/norvi-xn/), [ESP32 PLC page](https://norvi.io/esp32-plc-norvi/)
- EdgeBox-ESP-100: CE, FCC, UKCA, RoHS in retailer listings. reComputer R1100: CE, FCC, TELEC, RoHS, REACH; no UL found. — [OpenELAB](https://openelab.io/products/seeed-studio-edgebox-esp-100), [Seeed wiki](https://wiki.seeedstudio.com/recomputer_r1100_intro/)
- KinCony: CE only as seller claims on marketplace listings. — [Made-in-China](https://www.made-in-china.com/showroom/29473f278db1de5e/product-list/Electrical-Control-System-1.html)
- Waveshare relay modules: no CE/UL/RCM declaration found (FCC statement in a third-party manual copy for the 6-channel board). M5Stack StamPLC: none found. — [Waveshare](https://www.waveshare.com/esp32-s3-eth-8di-8ro.htm), [manual copy](https://manuals.plus/waveshare/esp32-s3-relay-6ch-industrial-6-channel-wifi-relay-module-manual), [M5Stack](https://shop.m5stack.com/products/m5stamp-plc-controller-with-m5stamps3)

Australian rules
- ACMA: suppliers (manufacturers/importers) must arrange testing, register as responsible supplier, keep compliance records and label with the RCM. A CE mark alone does not show compliance or permit the RCM. — [ACMA: what you must do](https://www.acma.gov.au/know-what-you-must-do), [step 5](https://www.acma.gov.au/step-5-label-your-product), [step 2](https://www.acma.gov.au/step-2-show-your-product-complies)
- EESS (electrical safety) "in-scope" equipment is above 50 V AC or 120 V DC and designed or marketed for household/personal use; extra-low-voltage gear is out of scope but must still be electrically safe and may still fall under ACMA. — [EESS definitions](https://www.eess.gov.au/wp-content/uploads/2024/07/EESS-Inscope-Equipment-Definitions-and-Risk-Levels-v4.3-Approved.pdf), [EESS FAQ](https://www.eess.gov.au/about/faq/)

### Inferences
Grading (a judgement from the evidence above, not a formal classification):
- Industrial, third-party safety listed: Arduino/Finder Opta, Revolution Pi, Strato Pi CM (limited field I/O).
- Industrial design, mainly CE self-declaration or unverified listing: Industrial Shields ESP32 PLC, Controllino, Iono Pi / Iono RP, NORVI, EdgeBox, reComputer R1100, EQSP32.
- Maker/hobby grade for customer-site purposes: KinCony, Waveshare relay boards, M5Stack StamPLC.
- A 12-24 VDC controller fed by a separately compliant (RCM-marked) power supply most likely avoids EESS in-scope status, but relays switching 230 V still have to be safe, and ACMA EMC obligations remain. Buying through an Australian distributor likely leaves the RCM responsibility with them; direct import likely puts it on the importer. Confirm with a compliance consultant.

### Gaps
- RCM: not verified for any product, including the Opta. Ask each supplier for their Supplier Declaration of Conformity and responsible-supplier details; search the national database on eess.gov.au.
- UL file numbers were not checked in UL Product iQ.
