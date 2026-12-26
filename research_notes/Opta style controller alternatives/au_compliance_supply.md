# Australian (Queensland) compliance and local supply for small programmable controllers

Research date: 26 December 2026. **Method limit:** direct page fetches failed for eess.gov.au, acma.gov.au and legislation.gov.au (outside this session's allowed network domains). Every finding below comes from web-search result summaries of the linked pages, not from reading the pages. Verify wording, section numbers and prices at source before relying on them.

## KQ1. RCM, EESS, ACMA radio/EMC, and who is the responsible supplier

### Takeaway
If you import in-scope gear yourself, you take on supplier duties (registration, RCM, compliance records). Even as installer only, a Queensland electrical contractor is expected to confirm the equipment is safe and compliant and not install it if it is not.

### Cited Findings
- EESS electrical safety scope is low-voltage equipment (above 50 V AC or 120 V ripple-free DC, below 1000 V AC / 1500 V DC) — [ABLIS Qld registration](https://ablis.business.gov.au/service/qld/electrical-equipment-safety-system-eess-responsible-supplier-registration/4140)
- Equipment exclusively for commercial, industrial, medical, extra-low-voltage or high-voltage use is not in scope — [EESS not in scope](https://eess.gov.au/equipment/not-in-scope)
- Equipment designed or marketed for household, personal or similar use is in scope even if also marketed for commercial or industrial use — [EESS Equipment Safety Rules](https://www.eess.gov.au/wp-content/uploads/2019/04/003-Equipment-Safety-Rules.pdf) (attribution taken from a search summary)
- To sell in-scope equipment, the Responsible Supplier must be registered on the EESS database and the equipment must carry the RCM. Level 2 and 3 equipment must be registered; Level 1 registration is voluntary — [EESS in-scope registration](https://eess.gov.au/registration/registration-in-scope-electrical-equipment)
- An electrical contractor who directly imports or manufactures in-scope equipment becomes a responsible supplier and must meet EESS requirements before selling it. Contractor-supplied in-scope equipment must be traceable to a registered responsible supplier — [WorkSafe Qld, supply as part of your job (2023)](https://www.worksafe.qld.gov.au/news-and-events/newsletters/esafe-newsletters/esafe-editions/esafe-electrical/2023-newsletters/february-2023/do-you-supply-electrical-equipment-as-part-of-your-job)
- For customer-supplied overseas equipment, the contractor must still take reasonable steps to confirm safety and should not install unsafe or non-compliant equipment — [same WorkSafe article](https://www.worksafe.qld.gov.au/news-and-events/newsletters/esafe-newsletters/esafe-editions/esafe-electrical/2023-newsletters/february-2023/do-you-supply-electrical-equipment-as-part-of-your-job)
- Importers have duties under the Electrical Safety Act 2002 (Qld) to ensure equipment is electrically safe — [Qld legislation](https://www.legislation.qld.gov.au/view/pdf/inforce/current/act-2002-042)
- ACMA: a supplier is a person in Australia who is the manufacturer or importer. Suppliers of products needing a label under an ACMA notice must register on the EESS database as Responsible Supplier and hold compliance documentation — [ACMA](https://www.acma.gov.au/know-what-you-must-do), [EMC Labelling Notice](https://www.legislation.gov.au/F2018L00028/2021-11-17/2021-11-17/text/original/pdf)
- The RCM covers two separate schemes: EESS electrical safety and ACMA labelling — [EESS, ACMA use of RCM](https://eess.gov.au/rcm/acma-requirements-use-of-rcm)
- ACMA consulted in November 2026 on folding the EMC Standard and EMC Labelling Notice into the General Equipment Rules, stated as not intended to change substantive obligations apart from noted exceptions — [ACMA proposed changes](https://www.acma.gov.au/sites/default/files/2026-11/Proposed%20changes%20to%20equipment%20regulation.pdf)
- Cellular (4G) equipment also sits under ACMA's telecommunications customer equipment rules; a secondary source says record retention rose from 2 to 7 years from 3 December 2026 — [Nemko blog](https://www.nemko.com/blog/australia-acma-adopts-as-nzs-6236812026-and-extends-compliance-record-retention?hs_amp=true) (not verified with ACMA)

### Inferences
- A 24 V DC-powered controller is not automatically outside EESS. The Opta's relays are rated 250 V AC (see KQ4), and Shelly Pro units are mains devices. Classification depends on the product's rated voltage and how it is marketed; get it checked rather than assume "ELV" or "industrial".
- An industrial PLC may fall outside EESS safety registration yet still need the RCM for ACMA EMC, and for radio if it has Wi-Fi, Bluetooth or 4G.
- Buying from an Australian distributor who is the registered supplier moves the supplier duties off the installer. Importing directly and on-selling to a customer puts them on the contractor.

### Gaps
- No source settled whether importing for your own use (not on-selling) makes you a "supplier".
- No source gave the EESS risk level or in-scope status of a programmable controller specifically.
- ACMA radio standards (short-range devices, EME) for Wi-Fi/BLE/4G modules were not researched in detail.

## KQ2. AS/NZS 3000, AS/NZS 61439, safety functions, cabling, cyber security

### Takeaway
Treat the controller as part of the electrical installation (test and certify), check whether adding it affects switchboard verification, do not use it as the safety system, and note that the 2026 smart-device cyber rules target consumer products, not business-to-business ones.

### Cited Findings
- A Qld electrical contractor who connects tested installation work to supply must give a certificate of testing and compliance, certifying compliance with the wiring rules, and keep a copy for at least 5 years — [Electrical Safety Regulation 2013 s227](https://classic.austlii.edu.au/au/legis/qld/num_reg/esr2013n213287/s227.html); [WorkSafe Qld](https://www.worksafe.qld.gov.au/laws-and-compliance/electrical-safety-laws/issuing-certificates-of-compliance)
- A commercial source says this now sits at s229 of the Electrical Safety Regulation 2026, in force 1 September 2026 — [TradieForms](https://tradieforms.com.au/resources/when-is-qld-cotc-required); [Qld legislation SL 2026 No. 113](https://www.legislation.qld.gov.au/view/whole/pdf/inforce/2026-11-20/sl-2026-0113) appears to be the new instrument (not opened)
- Qld ESO (2022) allowed AS/NZS 3439 or 61439 for switchboards above 125 A or 10 kA until an AS/NZS 3000 amendment applies; compliance evidence is a manufacturer/importer declaration backed by a test report or compliance folder — [WorkSafe Qld 2022](https://www.worksafe.qld.gov.au/news-and-events/newsletters/esafe-newsletters/esafe-editions/esafe-electrical/2022-newsletters/october-2022/update-changes-for-switchboards-with-a-connected-load-exceeding-125-amps-or-subject-to-a-fault-level-of-10ka-or-greater) (dated; current status unknown)
- A contractor blog says altering a switchboard can count as a new assembly under AS/NZS 61439, needing design and routine verification — [DLG Electrical](https://dlgelectrical.com.au/dlg-blog/switchboard-upgrade-regulations/) (commercial source)
- AS/NZS 4024.1604:2019 is the emergency stop design standard — [Standards Australia](https://store.standards.org.au/product/as-nzs-4024-1604-2019); electrical/electronic realisation is covered by IEC 60204-1
- A plant assessor states an e-stop is a complementary protective measure, not a substitute for safeguarding — [assessor.com.au](https://www.assessor.com.au/e-stop-update/) (secondary)
- Cabling: customer telecommunications cabling is governed by the Telecommunications (Cabling Provider) Rules 2025, with Open, Restricted and Lift registrations — [ACMA Cabling Provider Rules](https://www.acma.gov.au/cabling-provider-rules); [categories](https://www.acma.gov.au/categories-cabling-registration)
- Cyber: the smart device standards cover consumer-grade connectable products intended or likely to be used for personal, domestic or household use; Home Affairs FAQ says they do not apply to business or B2B products — [Home Affairs FAQ](https://www.homeaffairs.gov.au/cyber-security-subsite/files/frequently-asked-questions-security-standards-for-smart-devices.pdf); [Rules F2025L00276](https://www.legislation.gov.au/F2025L00276/latest)
- They apply to products manufactured on or after 4 March 2026 — [Home Affairs](https://www.homeaffairs.gov.au/about-us/our-portfolios/cyber-security/security-standards-for-smart-devices)
- Manufacturers must provide a statement of compliance; suppliers must supply in-scope products with it; both keep it 5 years — [Home Affairs factsheet](https://www.homeaffairs.gov.au/cyber-security-subsite/files/factsheet-security-standards-for-smart-devices-and-consumer-grade-rules.pdf)

### Inferences
- A general-purpose controller (Opta, Controllino, ESP32 boards, Shelly) should not perform e-stop, guard interlock or other safety functions. Use a hardwired safety relay or a rated safety PLC designed under AS/NZS 4024.1 / IEC 60204-1 / ISO 13849; the controller may monitor status only. This is standard engineering practice; no regulator statement saying so was retrieved.
- Ethernet cabling run from the controller to customer equipment connected to the telecommunications network may need a registered cabler; confirm before doing it on an electrical licence alone.
- Home-oriented devices such as Shelly are likely within the cyber rules; industrial controllers marketed only to business are likely outside.

### Gaps
- Could not confirm the current AS/NZS 3000 edition/amendment status or the current 61439 transition position.
- No source quoted an explicit "standard PLC must not implement e-stop" rule.
- Did not confirm which cabling registration applies to control-panel Ethernet.
- AS/NZS 3000 clauses specific to controllers (isolation, segregation of ELV and LV, control circuit protection) were not retrieved.

## KQ3. Australian suppliers and AUD prices

### Takeaway
Arduino Opta, Shelly Pro, Teltonika and Revolution Pi have findable Australian supply; Finder Opta, Norvi and KinCony showed no Australian price. Prices are undated search snapshots.

### Cited Findings

| Device | Supplier | AUD price | GST | Source |
|---|---|---|---|---|
| Opta Lite | Core Electronics | 274.95 | inc | [link](https://core-electronics.com.au/arduino-opta-lite.html) |
| Opta RS485 | Little Bird | 388.85 (layout ambiguous) | inc | [link](https://littlebirdelectronics.com.au/collections/all?page=114) |
| Opta WiFi (AFX00002) | Little Bird | 518.36 | not stated | [link](https://littlebirdelectronics.com.au/products/arduino-opta-wifi.md) |
| Opta WiFi (AFX00002) | Mouser AU | 322.38 and 288.55 (two snapshots) | not stated | [link](https://au.mouser.com/ProductDetail/Arduino/AFX00002?qs=IPgv5n7u5QZUwy7DnbCAfQ%3D%3D) |
| Opta WiFi | DigiKey AU | 293.88 | not stated | [link](https://www.digikey.com.au/en/products/filter/controllers/programmable-plc-pac/814) |
| Opta AFX00007 | element14 AU | 392.32 (431.55) | bracket likely inc | [link](https://au.element14.com/c/automation-process-control/process-controllers-programmers-indicators/programmable-logic-controllers-plcs/plc-processors?brand=arduino&product-range=opta-series) |
| Opta Ext D1608E | Core Electronics | 269.95 | inc | [link](https://core-electronics.com.au/arduino-pro-opta-ext-d1608e.html) |
| Opta Ext A0602 | Core Electronics | 394.95 | inc | [link](https://core-electronics.com.au/arduino-pro-opta-ext-a0602.html) |
| Shelly Pro 1PM | OzSmartThings / Smart Home AU | 91.99 / 73.59 | not stated | [link](https://www.ozsmartthings.com.au/products/shelly-pro-1pm), [link](https://www.smarthome.com.au/product/shelly-pro-1pm-relay-switch/) |
| Shelly Pro 2PM | Smart Home AU | 104.79 | not stated | [link](https://www.smarthome.com.au/product/shelly-pro-2pm-double-relay/) |
| Shelly Pro 4PM | OzSmartThings (sold out) / Smart Home AU / Ohmly | 133.59 / 166.99 / 193.99 | not stated | [link](https://www.ozsmartthings.com.au/products/shelly-pro-4pm), [link](https://www.smarthome.com.au/product/shelly-pro-4pm-relay-switch/), [link](https://ohmly.com.au/collections/shelly) |
| Teltonika RUT956 (4G router, not a PLC) | RS AU / PLE / ipTrading | 505.05 / 489 / 563.94 | RS ex; ipTrading inc; PLE not stated | [link](https://au.rs-online.com/web/p/routers/0735291), [link](https://www.ple.com.au/products/661242/teltonika-rut956-industrial-cellular-router), [link](https://www.iptrading.com.au/products/teltonika-rut956-rut956-cellular-network-router-4g-lte-dual-sim-wi-fi-au-plug) |
| RevPi Core SE 8GB | Core Electronics (out of stock) | 549.95 | inc | [link](https://core-electronics.com.au/revpi-core-se-8gb.html) |
| RevPi Flat S 32GB | Mouser AU | 818.84 | not stated | [link](https://au.mouser.com/en/c/?tradename=Revolution+Pi) |

- Shelly: Alloys presents itself as an Australian Shelly distributor (trade account) — [Alloys](https://www.alloys.com.au/brands/shelly)
- Revolution Pi: BRE Services (Thomastown VIC) is the Australian sales partner — [BRE Services](https://breservices.com.au/brand/revolution-pi/)
- Controllino: IoT Store lists MICRO, MINI, MEGA, MAXI shipping from Perth; no price figures retrieved — [IoT Store](https://iot-store.com.au/products/controllino-maxi-automation)
- Controllino says it has ended its collaboration with Industrial Shields, which is no longer an authorised Controllino reseller — [Controllino](https://www.controllino.com/)
- Industrial Shields: listed by [Mouser AU](https://au.mouser.com/c/?m=Industrial+Shields) and an [RS AU ESP32 PLC listing](https://au.rs-online.com/web/p/plcs-programmable-logic-controllers/2768687); no price retrieved
- Teltonika also: Optical Solutions is a trade-only distributor — [Optical Solutions](https://opticalsolutions.com.au/product/rut956-4g-industrial-router-kit)
- Finder Opta Lite (8A.04.9.024.8300) overseas reference only: USD 181.05 — [Controls Depot](https://controlsdepot.com/finder-8a-04-9-024-8300.html)
- Norvi is Sri Lanka-based and prices in USD — [Norvi shop](https://shop.norvi.lk); KinCony sells direct — [KinCony](https://www.kincony.com/)

### Inferences
- Norvi and KinCony would likely be direct imports, putting supplier duties on the importer.

### Gaps
- No AUD price for Finder Opta, Controllino, Industrial Shields, Norvi, KinCony or Teltonika TRB series.
- No Australian stockist found for Norvi or KinCony.
- RS AU and element14 prices for the three main Opta variants not retrieved.

## KQ4. Is RCM marking verifiable?

### Takeaway
RCM could not be verified for Arduino Opta, Finder Opta or any other PLC-style option. Only Shelly had retailer (not regulator) RCM claims.

### Cited Findings
- Opta documentation and listings surfaced show cULus, ENEC, CE (and UKCA/CE declarations), with no RCM mentioned — [Core Electronics Opta Lite](https://core-electronics.com.au/arduino-opta-lite.html.plain.md); [Arduino CE DoC](https://docs.arduino.cc/static/fa6b8fb5a600c4d0c794070c581bbbfa/Arduino_AFX00001-DoC_CE.pdf)
- Opta datasheet: four relays rated 250 V AC, 10 A; no built-in short-circuit protection (external fuse required); operating -20 to 50 C; IP20 — [Opta datasheet](https://core-electronics.com.au/media/erp/files/be/afx00001-afx00002-afx00003-datasheet-be3414af.pdf)
- Smart Home AU says all its Shelly devices carry RCM for AU/NZ — [Smart Home AU](https://www.smarthome.com.au/product/shelly-pro-1pm-relay-switch/); Ohmly describes RCM-compliant stock from the authorised distributor — [Ohmly](https://ohmly.com.au/collections/shelly)
- No RCM information surfaced on Norvi or KinCony pages — [Norvi](https://norvi.lk/), [KinCony](https://www.kincony.com/)

### Inferences
- Absence from search results does not show a product lacks RCM. Before install: look for the RCM on the unit or packaging, ask the Australian distributor for the Supplier's Declaration of Conformity and Responsible Supplier name, and search the [EESS database](https://equipment.erac.gov.au).
- CE, UL or ENEC marks are not a substitute for the RCM.

### Gaps
- Arduino's and Finder's current certification pages and datasheet compliance sections were not opened.
- EESS/ERAC database and ACMA registrations were not searched directly (no access).
- No verification for Controllino, Industrial Shields, Revolution Pi or Teltonika RCM status.
- No Arduino datasheet statement on safety-critical use was retrieved.
