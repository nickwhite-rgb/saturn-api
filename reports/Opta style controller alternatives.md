# Keep the Opta, but buy WiFi

**Yes, there are other devices Claude can program directly, but none clearly beats the Opta for your kind of work.** "Directly" means Claude writes the program as text and loads it with a command, with no clicking through a maker's app. Stay with the Opta, write it in Arduino code, and buy the **WiFi model** if you want updates through Arduino's cloud service, because [the Lite and RS485 models cannot do that](https://docs.arduino.cc/arduino-cloud/reference/supported-boards-capabilities/). Add **Shelly Pro** for simple switching and power monitoring, and look at **WAGO CC100** or **Revolution Pi** for bigger jobs. **Before any of them goes to a customer, get written proof of RCM**: it was confirmed only for Shelly Pro, and not for the Opta. Remote updating is possible, but test it on your bench first.

## Which one for which job

```mermaid
flowchart TD
    A["What is the job?"] --> B["Pumps, tanks, farm gear,<br/>small machines"]
    A --> C["Switch mains loads<br/>or measure power"]
    A --> D["Bigger control job,<br/>lots of logic or data"]
    A --> E["Site with no wired internet"]
    B --> B1["Arduino Opta"]
    C --> C1["Shelly Pro"]
    D --> D1["WAGO CC100<br/>or Revolution Pi"]
    E --> E1["Add a Teltonika 4G router<br/>to any of the above"]
```

How easily Claude can work with each (my judgement, more blocks is easier):

```text
Shelly Pro            █████  sends a small script over the network
Revolution Pi         ████░  a small Linux computer, Python
Opta (Arduino code)   ████░  builds and loads from commands
ESP32 look-alikes     ████░  same idea as the Opta
WAGO CC100            ███░░  works, needs some web setup first
CODESYS brands        ██░░░  needs a Windows PC with their software
Siemens S7, Beckhoff  █░░░░  heavy maker software
LOGO!, Eaton easyE4   ░░░░░  no text route found
```

One catch with the Opta: **stick to Arduino code**. Arduino's ladder-style software, PLC IDE, [only runs on Windows](https://www.hackster.io/news/arduino-brings-modbus-tcp-over-the-air-updates-to-the-arduino-plc-ide-1-1-0-f5b2c6539b22) and is a point-and-click program. Arduino code [builds from the command line](https://forum.arduino.cc/t/arduino-opta-ota-error-during-upload/1135425).

## The shortlist in plain words

### Arduino Opta (your baseline)
- [8 inputs (on/off or 0-10 V) and 4 relays, -20 to +50 °C, IP20, UL and CE marks](https://robu-prod-media.s3.ap-south-1.amazonaws.com/uploads/2024/08/AFX00001-AFX00002-AFX00003-ARDUINO-Opta-Datasheet.pdf). RCM is not listed.
- 4-20 mA sensors need the [analog add-on](https://core-electronics.com.au/arduino-pro-opta-ext-a0602.html) (about A$395).
- IP20 means it lives inside an enclosure.

### Shelly Pro: easiest to program, but not a PLC
- Claude can [send it a script over the network](https://shelly-api-docs.shelly.cloud/gen2/Scripts/Overview).
- A [certificate listing RCM](https://kb.shelly.cloud/__attachments/a_00413a091d9cde9f8f69bc0d00d926d996385f35c982f6c4935c185688a8a365/Shelly%20Pro%204PM%20AU%20NZ%20Certificate%20for%20Suitability.pdf?cb=bf1dfbe745a331cc5b7a0f23e1a52d63) exists for the Pro 4PM. **It expires 31 May 2027**, so ask for the renewal and check it covers the version you buy.
- Good for switching and monitoring. Not for machine control.

### WAGO CC100: the big-brand step up
- Runs [Python, C++ or CODESYS](https://www.wago.com/global/automation-technology/discover-plcs/compactcontroller100).
- Dear: one version is [NZ$1,713 plus GST in New Zealand](https://nz.rs-online.com/web/p/plcs-programmable-logic-controllers/0303275). No Australian price found.
- [Update old firmware](https://certvde.com/de/advisories/VDE-2024-047) (there was a security hole) and change the default password.

### Revolution Pi: tough Linux box
- The Connect 5 model is [UL listed and rated -25 to +60 °C](https://revolutionpi.com/fileadmin/downloads/datasheets/Datasheet_RevPi-Connect-5.pdf) (less at full load).
- Inputs and relays are [extra modules](https://revolutionpi.com/en/ordering/overview-products-and-prices).
- Has an [Australian sales partner](https://breservices.com.au/brand/revolution-pi/).

### Opta look-alikes: close, but weaker paperwork
- **[Industrial Shields](https://www.industrialshields.com/shop/esp32-plc-38r-2906)**: many more inputs and outputs. No UL listing found for its ESP32 models. If one update leaves out the remote-update code, [you need a cable on site to recover](https://docs.industrialshields.com/esp32plc/esp32-plc-remote-programming/).
- **[Controllino](https://www.controllino.com/wp-content/uploads/2023/05/CONTROLLINO_MAXI_AUTOMATION_Datasheet.pdf)**: more relays, older chip, indoor use. No remote-update guide found.
- **[NORVI](https://norvi.io/norvi-x/)**: cheap, has 4-20 mA options, but you would likely import it yourself. Its temperature claims disagree with each other.
- **Skip for customer sites:** KinCony, Waveshare relay boards and M5Stack. Little or no certification proof was found.

### Rough price of the box

```text
Shelly Pro 1PM        █                  A$74 to 92
Opta Lite             ████               about A$275
Opta WiFi             █████ to ███████   A$290 to 520
Teltonika 4G router   ███████ to ████████  A$490 to 565
Revolution Pi Core SE ████████           A$550 (no field I/O)
```

These are undated online prices, some with GST and some not stated. Sources: [Shelly](https://www.smarthome.com.au/product/shelly-pro-1pm-relay-switch/), [Opta Lite](https://core-electronics.com.au/arduino-opta-lite.html), [Opta WiFi low](https://au.mouser.com/ProductDetail/Arduino/AFX00002?qs=IPgv5n7u5QZUwy7DnbCAfQ%3D%3D), [Opta WiFi high](https://littlebirdelectronics.com.au/products/arduino-opta-wifi.md), [Teltonika](https://www.ple.com.au/products/661242/teltonika-rut956-industrial-cellular-router), [Revolution Pi (was out of stock)](https://core-electronics.com.au/revpi-core-se-8gb.html).

## Remote updates work, with traps

```mermaid
flowchart LR
    A["Claude on your<br/>office laptop"] --> B["Bench unit<br/>test here first"]
    B --> C{"A person<br/>approves"}
    C --> D["Secure link<br/>(cloud or VPN)"]
    D --> E["4G router or<br/>site internet"]
    E --> F["Controller"]
    F --> G["Contactor"]
    G --> H["Pump or machine"]
    S["Hard-wired e-stop, overload,<br/>float and pressure switches"] --> G
```

**Traps with the Opta**
- Arduino Cloud's [free plan has no remote updates](https://docs.arduino.cc/arduino-cloud/spaces-plans-account/plans-limits-quotas/).
- The [first load must be by USB](https://docs.arduino.cc/arduino-cloud/sketches-editor/upload-over-the-air/).
- A user [reported remote uploads by command failing on the Opta](https://forum.arduino.cc/t/title-ota-upload-broken-via-api-500-on-opta-both-api-key-and-user-token-legacy-endpoint-dead/1447310) in 2026. No confirmed fix was found. **This is the biggest thing to test.**
- No automatic "go back to the old program" feature was found. Some failed updates [needed hands on the unit](https://forum.arduino.cc/t/opta-ota-update-error/1267603).
- Paid plans are [priced in US dollars per year](https://cloud.arduino.cc/plans/). Sources disagree on the small plan (about US$50 to 72). The Team plan is US$1,000. Check your plan allows command (API) uploads and business use.

**Other routes**
- Shelly and Linux units need a path into the site, such as a 4G router with a VPN. Teltonika's remote service is [about A$50 per device per year](https://rfshop.com.au/product/teltonika-rms-credits/).
- Devices running ESPHome, a free tool for ESP32 chips, can [roll back a crashing update by themselves](https://esphome.io/changelog/2026.1.0/). It does not suit every board.
- Claude is best run on your own laptop, which can reach devices through the VPN. A cloud session has [restricted network access](https://code.claude.com/docs/en/cloud-environments).

**Safety rules**
- **E-stops, guards and overloads stay hard-wired.** Finder says its version of the Opta [is not safety rated](https://cdn.findernet.com/app/uploads/FAQ-FOCUS-OPTA-EN.pdf).
- A rollback cannot catch a program that runs fine but drives a pump wrongly.
- Nothing should restart unexpectedly after an update or power cut.
- Never put a controller straight onto the open internet. Attackers [targeted exposed PLCs at water sites](https://www.fbi.gov/investigate/cyber/alerts/2026/malicious-cyber-actors-targeting-water-and-wastewater-sector-internet--facing-programmable-logic-controllers-causing-operational-disruptions) in the US in 2026.
- Australian guidance says [switch remote access off when not in use](https://www.cyber.gov.au/business-government/secure-design/operational-technology-environments/industrial-control-systems-remote-access-protocol).

## Paperwork before it goes on a customer's site

- **RCM:** CE and UL do not replace it. A [CE mark alone does not permit the RCM](https://www.acma.gov.au/step-5-label-your-product).
- **Buy from an Australian supplier.** If you import in-scope gear yourself, [you take on the supplier's legal duties](https://www.worksafe.qld.gov.au/news-and-events/newsletters/esafe-newsletters/esafe-editions/esafe-electrical/2023-newsletters/february-2023/do-you-supply-electrical-equipment-as-part-of-your-job).
- **Customer-supplied gear:** you should [still not install it if it is unsafe or non-compliant](https://www.worksafe.qld.gov.au/news-and-events/newsletters/esafe-newsletters/esafe-editions/esafe-electrical/2023-newsletters/february-2023/do-you-supply-electrical-equipment-as-part-of-your-job).
- **Test and certify** as [normal Queensland electrical work](https://www.worksafe.qld.gov.au/laws-and-compliance/electrical-safety-laws/issuing-certificates-of-compliance).
- **Check two extras:** whether adding it to a switchboard [triggers AS/NZS 61439 checks](https://dlgelectrical.com.au/dlg-blog/switchboard-upgrade-regulations/), and whether the data cabling needs a [registered cabler](https://www.acma.gov.au/cabling-provider-rules).

## Next steps your team can run without you

**1. Office person: send this to each supplier**
> For part number ____, please send the Supplier's Declaration of Conformity, the name of the Australian responsible supplier, and confirm RCM covers the unit, its radio and its power supply.

**2. Tradesperson: build one bench rig**
- 2 x Opta WiFi (one is the spare), power supply, lamps for outputs, switches for inputs, 4G router.

**3. Tradesperson and Claude: pass these tests before any sale**
- Load by USB.
- Update remotely, over Wi-Fi and over the network cable.
- Send a deliberately broken program and see how you get it back.
- Pull the power halfway through an update.
- Confirm every output comes back in a safe state.

**4. Make a standard kit**
- One controller model, one router, one enclosure, one power supply, one wiring drawing, one pump/tank program.

**5. Write a one-page update procedure**

```mermaid
flowchart TD
    A["Claude makes the change"] --> B["Test on bench rig"]
    B --> C["Ring the customer,<br/>agree a time"]
    C --> D["Named staff member approves"]
    D --> E["Update ONE site"]
    E --> F{"Working<br/>properly?"}
    F -->|Yes| G["Record it, then<br/>do other sites"]
    F -->|No| H["Reload the saved old program<br/>or send someone"]
```

Name two people who can approve, so it does not all wait on one. Keep every customer's current program saved, and keep the cloud keys where Claude cannot use them without a person approving.

## What I could not check

- **Most findings come from search result summaries**, because many websites were blocked. The Opta datasheet was read directly, from a reseller's copy dated March 2025.
- **RCM** was not confirmed for the Opta, WAGO, Revolution Pi, Teltonika or any look-alike. Not finding it does not mean they lack it. You can [search the national database](https://equipment.erac.gov.au), which was not searched here.
- **Nothing was bench tested.** Remote updating over 4G was not verified for any product.
- **Prices and stock** need checking on the day.
- **Legal points** are a starting guide. Confirm them with the Electrical Safety Office or a compliance consultant.

## Bottom line

The choice of box matters less than the system around it: proof of RCM, hard-wired protection, a bench rig and a way to get an old program back. Get the Opta through those four and you have a product your team can repeat. If the remote-update test fails, keep the Opta for sites you can visit and trial Revolution Pi or an ESP32 controller for remote ones.
