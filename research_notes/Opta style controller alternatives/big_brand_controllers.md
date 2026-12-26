# Big-brand PLCs, edge controllers and smart relays that an AI coding agent can program

Research date: 26 December 2026. Context: customer sites in Australia; pumps and farm gear, building control, machine control, monitoring and alerts; remote updates wanted.

Method limit (applies to every section): findings come from web search result summaries, not full page reads. Page fetches to docs.arduino.cc, core-electronics.com.au and shelly-api-docs.shelly.cloud failed because the session's network settings do not allow them. Treat prices and fine technical detail as needing a check on the live page before purchase.

## 1. How would Claude get code onto each one? Manual GUI step? Licence fees?

### Takeaway
The cleanest text-only routes found are Shelly Pro (JavaScript sent over HTTP), Linux-based controllers (WAGO CC100, PLCnext, Siemens IOT2050, Moxa; SSH and/or containers) and Opta as an Arduino sketch. Classic ladder-style products (Siemens LOGO!, Eaton easyE4) depend on vendor Windows-style GUI software and are poor fits.

### Cited Findings

**Arduino / Finder Opta (baseline)**
- Programmable without licences via Arduino IDE or IEC 61131 languages; only the 8A.04-832C Finder variant also supports CODESYS — [UK retailer listing](https://ledcontrols.co.uk/finder-8a-04-9-024-8300-8a-series-opta-programmable-logic-relay.html)
- Arduino PLC IDE (IEC 61131-3, including ST) is Windows only, closed source, free to download — [Hackster](https://www.hackster.io/news/arduino-brings-modbus-tcp-over-the-air-updates-to-the-arduino-plc-ide-1-1-0-f5b2c6539b22)
- PLC IDE needs a device licence activation step; Finder's Opta comes with a pre-granted licence that must be activated — [Arduino](https://docs.arduino.cc/tutorials/opta/plc-ide-setup-license), [Finder](https://opta.findernet.com/en/tutorial/plc-ide-setup-license)
- PLC IDE uses the Arduino CLI bundled with its installer — [PLC IDE release notes](https://www.arduino.cc/en/software/ReleaseNotesPLCIDE/)

**Shelly Pro (scripting)**
- Scripts are created with `Script.Create` and filled with `Script.PutCode`, by HTTP GET or JSON POST to the device's `/rpc` endpoint — [Shelly docs](https://shelly-api-docs.shelly.cloud/gen2/Scripts/Overview)
- Uploads can be chunked using `append` — [Shelly tutorial](https://shelly-api-docs.shelly.cloud/gen2/0.14/Scripts/Tutorial)

**WAGO Compact Controller 100 (CC100)**
- Real-time Linux; programmable with CODESYS, or Python, Node-RED, C++; Docker can be added — [WAGO](https://www.wago.com/global/automation-technology/discover-plcs/compactcontroller100)
- Docker is installed as a package through the web interface's software upload, with data moved to SD card — [WAGO docker-ipk](https://github.com/WAGO/docker-ipk)
- SSH access uses a root account with a widely published default password that must be changed — [third-party guide](https://docs.daq.elektror.com/approved-devices/wago-cc100/)

**Phoenix Contact PLCnext**
- C++ route has a command-line toolchain: `plcncli generate code`, `build`, `deploy`. Output is a library for inclusion in PLCnext Engineer — [PLCnext Info Center](https://www.plcnext-community.net/robohelp/infocenter/te/Programming/PLCnext_toolchain/Using_PLCnCLI.htm), [CppExamples](https://github.com/plcnext/CppExamples)
- ST is a supported language inside the PLCnext Engineer editor; no command-line deploy path for ST projects was found — [features page](https://www.plcnext.help/te/Features_and_roadmaps/PLCnext_Engineer_features.htm)
- Firmware 2023.0+ ships with Podman; community guides run Python in containers and exchange process data over gRPC — [community guide](https://www.plcnext-community.net/makersblog/how-to-install-node-red-in-plcnext-with-podman/), [Python guide](https://plcnext-community.net/makersblog/read-and-write-plc-process-data-with-python)
- SSH as `admin` user is documented in community guides — [PLCnext Makers Blog](https://www.plcnext-community.net/?p=30625)

**CODESYS-based units (general; also WAGO, Weidmuller, Schneider, ABB, Finder 832C)**
- CODESYS can run Python scripts headless (`--runscript`, `--noUI`) from the Windows command line, e.g. in CI — [ABB CODESYS help](https://help.plc.abb.com/_cds_starting_script_via_command_line.html), [Schneider help](https://product-help.schneider-electric.com/Machine%20Expert/V2.2/en/CODESYS_Scripting/CODESYS_Scripting/modules/_cds_starting_script_via_command_line.html)
- PLCopen XML import is documented as a project menu command — [ABB help](https://help.plc.abb.com/AB270_en/_cds_cmd_import_PLCopenXML.html)
- Runtime licences are sold in the CODESYS Store (undated snapshot prices: Control Basic S from EUR 29; Control Standard S from USD 143; Standard L from USD 239). These apply to soft-PLC runtimes; PLC hardware may include its own — [CODESYS Store](https://store.codesys.com/en/licenses/runtime.html), [US store](https://us.store.codesys.com/licenses/runtime.html)

**Siemens S7 (TIA Portal)**
- SCL (Siemens' Structured Text) can be written to a file by code, then imported and compiled into blocks through TIA Portal Openness, the automation API — [Siemens forum](https://support.industry.siemens.com/forum/WW/en/posts/create-fc-ob-with-tia-portal-openness/296253), [Openness manual](https://support.industry.siemens.com/cs/attachments/109477163/TIAPortalOpennessenUS_en-US.pdf)

**Siemens LOGO!**
- LOGO! 9 was announced 9 March 2026, available from 1 April 2026 — [MarketScreener copy of Siemens release](https://www.marketscreener.com/news/siemens-presents-logo-9-the-new-generation-of-logic-controller-ce7e5fd9dc8eff26)
- Programmed with LOGO! Soft Comfort V9 (graphical engineering software) — [Siemens](https://www.siemens.com/logo-soft-comfort)
- A third-party blog reports an optional connectivity module with REST API, 4G, SMS, VPN; not verified against Siemens — [ControlByte](https://controlbyte.tech/blog/siemens-logo-9-part-1-hardware-first-program/)

**Siemens IOT2050 (Linux gateway)**
- Supports C/C++, Python, Java, Node.js/Node-RED; Basic model has no Debian preinstalled — [RS listing](https://au.rs-online.com/web/p/iot-gateways/2017731)
- Setup: flash the example image to microSD, then SSH — [Siemens forum, 2020](https://support.industry.siemens.com/tf/cl/en/posts/235023)

**Beckhoff (CX7000)**
- Programmed with TwinCAT 3 over Ethernet — [Beckhoff AU](https://www.beckhoff.com/en-au/products/ipc/embedded-pcs/cx7000-arm-r-cortex-r/cx7000.html)
- TwinCAT has an Automation Interface; its version tables list create/activate configurations and PLCopen XML import/export — [Beckhoff Infosys](https://infosys.beckhoff.com/content/1033/tc3_automationinterface/242684299.html)
- Licence requests and activation can also be driven by the Automation Interface — [Beckhoff Infosys](https://infosys.beckhoff.com/content/1033/tc3_automationinterface/21842420491.html)

**Schneider (Modicon M241)**
- EcoStruxure Machine Expert imports/exports PLCopen XML and supports Python script hooks in the IDE — [Schneider help](https://product-help.schneider-electric.com/Machine%20Expert/V2.2/de/exXML/exXML/D-SE-0089678.3.html), [product overview](https://product-help.schneider-electric.com/Machine%20Expert/V1.2/fr/SoGloRef/SoGloRef/Product_Offer/Product_Offer.htm)

**Eaton easyE4**
- easySoft offers ST, ladder, FBD and EDP; programs are built and transferred with easySoft. Only file import found was for user function blocks (`.uf7`) — [Eaton easySoft](https://www.eaton.com/ca/en-gb/catalog/machinery-controls/easysoft.html), [manual](https://es-assets.eaton.com/DOCUMENTATION/AWB_MANUALS/MN050009_EN.pdf)

**Teltonika (TRB246, RUT956 etc.)**
- RutOS supports user shell scripts and has a RutOS API for external applications and on-device scripts — [wiki](https://wiki.teltonika-networks.com/view/RUT956_Custom_Scripts), [Teltonika](https://www.teltonika-networks.com/newsroom/rutos-api-the-key-to-remote-control-and-flexible-customization)
- Teltonika states custom script writing is outside their technical support — [community forum](https://community.teltonika.lt/t/control-rut241-i-o-output-via-cli-remote-api-while-using-the-device/17041)

**Moxa**
- ioThinx 4530 runs Moxa Industrial Linux 3 (Debian 11) with C/C++ and Python libraries and a cross-compiler — [ioThinx 4530 manual](https://manuals.plus/m/7c9ae959234d320c8e041e60961c3661bb92371b74f2c6e3324d3216fbb95eaa)

**Advantech ADAM-6700**
- Linux gateway with built-in Node-RED and a C API — [DigiKey](https://www.digikey.com/en/product-highlight/a/advantech/adam-6700-intelligent-i-o-gateway-with-wise-edgelink)

**Weidmuller u-control**
- UC20 web model uses the built-in browser tool u-create web; u-create studio (CODESYS V3.5 based) applies to other variants — [RS](https://uk.rs-online.com/web/p/plcs-programmable-logic-controllers/2875467), [Weidmuller datasheet](https://datasheet.weidmueller.com/pdf/en/1334950000/scope/1)
- Newer u-OS is an open Linux OS that can run CODESYS — [Weidmuller u-OS](https://www.weidmuller.com/u-os)

**Industrial Shields (not a "big brand", but stocked by RS)**
- Arduino-based PLCs programmed with the Arduino IDE — [RS Australia](https://au.rs-online.com/web/b/industrial-shields)

**OpenPLC (open-source runtime, extra option)**
- Runtime v4 accepts an uploaded program ZIP over HTTPS REST (`/api/login`, `/api/upload-file`), supports ST; the API is meant for its editor rather than direct use — [API docs](https://github.com/Autonomy-Logic/openplc-runtime)

### Inferences
- How an agent would likely work with each (not all verified end to end):

| Device | Likely route for Claude | Vendor GUI needed? | Extra licence |
|---|---|---|---|
| Opta (sketch) | C++ with arduino-cli | No for USB upload | None |
| Opta (PLC IDE/ST) | Windows GUI | Yes | Activation |
| Shelly Pro | HTTP/RPC JavaScript | No after network setup | None found |
| WAGO CC100 (Python/Docker) | SSH/SCP | One-off web setup for Docker | None found |
| PLCnext (Python in container) | SSH + Podman | Possibly one-off for gRPC/variables | None found |
| IOT2050 / Moxa | SSH, Python | No after imaging | None found |
| Teltonika | Shell scripts, API | Web setup | RMS credits |
| CODESYS units | Python scripting on a Windows PC with CODESYS | Usually project setup | Varies |
| S7 | SCL + Openness on Windows with TIA Portal | Yes, in practice | TIA Portal paid |
| Beckhoff | TwinCAT Automation Interface on Windows | Yes, in practice | Likely runtime licences |
| LOGO!, easyE4 | GUI only as far as found | Yes | Engineering software |

- "Arduino-cli can compile and upload Opta sketches" rests on the Opta being a standard Arduino target (background knowledge); no source for it was retrieved in this research.
- Windows-only tools (PLC IDE, TIA Portal, TwinCAT, CODESYS) cannot run inside a Linux cloud coding session; Claude would need to run on a Windows PC or only produce files for a person to import.
- Running Python on a Linux controller gives up the usual PLC scan-cycle behaviour and watchdog conventions; machine-control jobs need extra care (safe output states on crash or lost network).

### Gaps
- No evidence on arduino-cli over-the-air upload to Opta; official docs could not be fetched.
- Whether CODESYS PLCopen XML import can be done fully headless via the scripting API was not confirmed (believed possible, unverified).
- TIA Portal, TwinCAT engineering and runtime licence prices not found.
- ABB AC500-eCo: only its CODESYS-style help pages for command line/import surfaced; no product-specific detail.
- Script size/memory limits for Shelly not retrieved.
- Whether LOGO! 9 supports text programming: no Siemens source says it does.

## 2. Remote updates, I/O, Australian availability and price, certifications (RCM)

### Takeaway
Remote update paths exist for Opta, CODESYS units, Teltonika and (with some care) Shelly and Linux controllers, but most need either a paid cloud service or your own VPN. RCM was positively confirmed only for Shelly Pro devices; for every other brand it remains to be checked.

### Cited Findings

**Opta**
- PLC IDE 1.1.0 (March 2026) added Modbus TCP over-the-air updates and "remote lifecycle management", plus a watchdog — [Arduino blog](https://blog.arduino.cc/2026/03/03/new-plc-ide-version-1-1-0-brings-remote-lifecycle-management-to-opta/), [release notes](https://www.arduino.cc/en/software/ReleaseNotesPLCIDE/)
- Arduino Cloud integration exists for PLC IDE — [Arduino](https://docs.arduino.cc/tutorials/opta/plc-ide-cloud-support). Forum users report mixed OTA results — [forum](https://forum.arduino.cc/t/connect-opta-wifi-to-arduino-iot-cloud/1420529)
- Certifications listed: cULus, ENEC, FCC, CE, CB, UKCA. RCM not listed — [Arduino datasheet](https://cdn.sparkfun.com/assets/4/c/e/8/c/AFX00001-AFX00002-AFX00003-datasheet.pdf)
- AUD retail (inc GST, undated): Opta Lite A$277.00 at [Pakronics](https://www.pakronics.com.au/products/arduino-opta-lite-ard-afx00003); A$351.45 at [Little Bird](https://littlebirdelectronics.com.au/products/arduino-opta-lite-micro-plc-ethernet-and-usb-c-ports.md). Opta WiFi A$339.95 at [Core Electronics](https://core-electronics.com.au/arduino-opta-wifi.html.md), A$365.57 at [Pakronics](https://pakronics.com.au/products/arduino-opta-wifi-ard-afx00002). Expansions: D1608E A$269.95, A0602 A$394.95 at [Core Electronics](https://core-electronics.com.au/arduino-pro-opta-ext-a0602.html.md)

**Shelly Pro**
- Shelly Pro 4PM AU/NZ Certificate of Suitability lists RCM (AS/NZS 4417, EESS), issued 31 May 2022, expires 31 May 2027 — [certificate](https://kb.shelly.cloud/__attachments/a_00413a091d9cde9f8f69bc0d00d926d996385f35c982f6c4935c185688a8a365/Shelly%20Pro%204PM%20AU%20NZ%20Certificate%20for%20Suitability.pdf?cb=bf1dfbe745a331cc5b7a0f23e1a52d63). Certificates also exist for [Pro 1PM/2PM](https://kb.shelly.cloud/__attachments/a_06cdd99c895ce0822beb0d629bbf3823ae258d22155d25b482b2d419425a6ec3/Shelly%20PRO%201PM&2PM%20AU%20NZ%20certificate%20for%20Suitability.pdf?cb=4c3e62e945c0178aad2d043ee114790b) and [Pro 3](https://kb.shelly.cloud/__attachments/266174494/Shelly%20Pro%203%20AU%20NZ%20Certificate%20for%20Suitability%20.pdf?inst-v=cc5497f2-2939-4bc5-b901-8efc95a34e87)
- Pro 4PM V2: A$168.99 (shown sold out) at [OzSmartThings](https://www.ozsmartthings.com.au/products/shelly-pro-4pm); A$224.77 at [MyDeal](https://mydeal.com.au/shelly-pro-4pm-9486750)
- Australian sellers/distributors include [Alloys](https://www.alloys.com.au/brands/shelly) and [Ohmly](https://ohmly.com.au/collections/shelly)

**WAGO**
- No AU price found for CC100. A CC100-family listing (751-9401) at RS New Zealand: NZ$1,712.90 ex GST — [RS NZ](https://nz.rs-online.com/web/p/plcs-programmable-logic-controllers/0303275)
- element14 Australia lists 751-9301 (price not reliably captured) — [element14](https://au.element14.com/wago/751-9301/controller-2i-o-analog-8-i-4-o/dp/3929186)
- CC100 firmware up to 4.5.10 (FW27) had a root-level file deletion vulnerability, fixed in 4.6.3 (FW28) — [CERT@VDE](https://certvde.com/de/advisories/VDE-2024-047)

**Phoenix Contact**
- AXC F 1152: Yocto real-time Linux, Proficloud connection, high-level language and IEC 61131-3 — [Phoenix AU](https://www.phoenixcontact.com/en-au/products/controller-axc-f-1152-1151412)
- RS Australia: a PLCnext CPU (listing appears to be AXC F 2152) A$1,464.64 ex GST — [RS AU](https://au.rs-online.com/web/p/plcs-programmable-logic-controllers/2055852). AXC F 1152 NZ$1,069.66 — [RS NZ](https://nz.rs-online.com/web/p/plcs-programmable-logic-controllers/2055853)

**Siemens**
- IOT2050 Advanced about A$1,174.83 — [RS AU](https://au.rs-online.com/web/p/iot-gateways/2017732); 6ES7647-0BB00-1YA2 A$1,148.95 — [RS AU](https://au.rs-online.com/web/p/iot-gateways/2823546)
- RS announced it stocks LOGO! 9 (7 December 2026); Ethernet, Modbus TCP/RTU, MQTT — [FinScans](https://finscans.com/news/2026/12/07/rs-adds-siemens-logo-9-logic-modules-to-industrial) (no AU price found)

**CODESYS Automation Server (fleet remote updates for CODESYS units)**
- Cloud or on-prem management with remote start/stop/reset and application updates; 1.40.0.0 (20 Nov 2026) added extra-file deployment with schedules; subscription, price not found — [CODESYS](https://www.codesys.com/products/automation-server/features/), [release page](https://www.codesys.com/ecosystem/release-lifecycle/releases-updates/automation-server/)

**Teltonika**
- RMS cloud platform (hosted on AWS) gives remote access; credit-based — [Teltonika RMS](https://teltonika-networks.com/tr/product/rms), [DigiKey RMS credit](https://www.digikey.co.uk/en/product-highlight/t/teltonika/rmscredit000-rms-credit). Remote control methods include RMS, SSH, HTTP, SMS, JSON — [wiki](https://wiki.teltonika-networks.com/view/TRB246_Remote_Monitoring_%26_Administration)

**I/O**
- Beckhoff CX7000: 8 DI / 4 DO built in, expandable by EtherCAT/bus terminals — [Beckhoff AU](https://www.beckhoff.com/en-au/products/ipc/embedded-pcs/cx7000-arm-r-cortex-r/)
- Advantech ADAM-6750: 12 DI / 12 DO; ADAM-6717: 8 AI, 5 DI, 4 DO — [Mouser datasheet](https://www.mouser.com/datasheet/2/638/ADAM_6717_6750_DS_042420_20200512202028-2010272.pdf); AU reseller: [Pacific Automation](https://pacificautomation.com.au/news/advantech-adam-6700-series-reliable-simple-and-cost-effective-distributed-i-o)

### Inferences
- Opta I/O is 8 inputs (digital/0-10 V) and 4 relay outputs, with WiFi and RS-485 depending on variant. This is background knowledge plus the datasheet's mention of RS-485 on AFX00001/2; verify counts on the datasheet.
- Shelly relays switch mains directly, which suits pumps and building loads within rating (motor loads still need a contactor). Shelly is not a general-purpose PLC: limited I/O and limited script engine.
- Remote updates on Linux controllers would most simply use a VPN (e.g. through a cellular router) plus SSH/SCP; this is a design suggestion, not a vendor-documented service.
- Do not equate CE or cULus with RCM. Before installing at customer sites, ask the Australian supplier for the RCM / supplier declaration for the exact part number (and any radio or cellular module, and the power supply).

### Gaps
- RCM status not found for Opta, WAGO, Phoenix, Siemens, Teltonika, Moxa, Advantech, Weidmuller, Beckhoff, Schneider, Eaton, ABB.
- No Finder Australia distributor or AUD price for the Finder-branded Opta was found. UK price for Finder Opta Lite GBP 103.46 special / 165.54 regular — [LED Controls](https://ledcontrols.co.uk/programmable-logic-controller/finder/finder-8a-04-9-024-8300-8a-series-opta-programmable-logic-relay.html).
- No AU price for Beckhoff, Teltonika, Moxa, Advantech, Weidmuller, Schneider, Eaton, ABB, LOGO! 9, CC100.
- Shelly Cloud Control API: no evidence found that it can push scripts remotely. Remote script updates may need a VPN or another on-site path to the device's `/rpc`; verify.
- Australian smart-device cyber security obligations were not researched.

## 3. Which are realistic for a small electrical contractor?

### Takeaway
Realistic shortlist: Opta (keep it, written as Arduino C++ rather than PLC IDE), Shelly Pro for simple mains switching and monitoring, and WAGO CC100 as the closest industrial-brand "Opta-like" step up. PLCnext is capable but dearer and fiddlier; S7, Beckhoff, LOGO!, easyE4 are a weak match for an agent-driven, text-only workflow.

### Cited Findings
- WAGO CC100 offers CODESYS or IEC-independent Python/Node-RED/C++ on real-time Linux — [WAGO](https://www.wago.com/global/automation-technology/discover-plcs/compactcontroller100)
- Siemens SCL can be generated as text and imported, but via TIA Portal Openness — [Siemens forum](https://support.industry.siemens.com/forum/WW/en/posts/create-fc-ob-with-tia-portal-openness/296253)
- A PLCnext user reported running out of storage installing Python packages in a container (firmware 2025.6) — [PLCnext forum/blog search result](https://forum.plcnext-community.net/t/podman-container-on-axc-2152/12966)
- Teltonika does not support custom scripting questions — [forum](https://community.teltonika.lt/t/control-rut241-i-o-output-via-cli-remote-api-while-using-the-device/17041)

### Inferences
- Ranking by fit (judgement, not sourced):
  1. **Opta** - cheapest industrial-style option found with AU retail stock; text route is Arduino C++; confirm RCM and OTA method first.
  2. **Shelly Pro** - easiest for Claude to program (plain HTTP), cheap, RCM confirmed; suited to switching, metering, alerts; not for machine control.
  3. **WAGO CC100** - strongest industrial-brand alternative with a real text/SSH route; roughly several times the Opta price (no AU price confirmed).
  4. **Teltonika** - good add-on for remote sites (cellular, VPN, SMS alerts, light I/O) alongside one of the above.
  5. **PLCnext AXC F 1152** - powerful and open, but around A$1,000+ plus I/O modules.
  6. **Siemens IOT2050 / Moxa / Advantech** - gateways for data and monitoring; check I/O, as some have little or none built in (IOT2050 has no field I/O in the basic gateway form).
  - Lower: Weidmuller, Schneider, ABB (CODESYS units: scriptable but Windows toolchain); S7, Beckhoff (heavier tooling and licensing); LOGO!, easyE4 (GUI-bound).
- Whatever is chosen, machine control and pump work should keep safety functions in hardware (e-stops, overloads, float cut-outs), with code changes tested on a bench unit before remote deployment and a way to roll back.

### Gaps
- No comparative, independent review of agent-driven (AI) programming across these platforms was found.
- Local technical support quality for each brand was not researched.
