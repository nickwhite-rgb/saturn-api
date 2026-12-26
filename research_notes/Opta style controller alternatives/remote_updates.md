# Remote / over-the-air program updating and fleet management for small industrial controllers on customer sites

## 1. Which options support command-line or API-driven remote deployment, and what do they cost?

### Takeaway
Arduino Cloud (Opta WiFi), ESPHome, balena and Linux-over-VPN all have a scriptable path Claude Code can drive; traditional PLC vendor services are mostly a VPN tunnel plus the vendor's (often Windows GUI) engineering software. Verification note: page fetches were blocked in this research session, so everything below rests on web-search summaries of the linked pages, not on the pages read in full.

### Cited Findings

Arduino Cloud / arduino-cloud-cli (Opta)
- Opta WiFi supports OTA; Opta RS485 and Opta Lite do not (Arduino Cloud path) — [Arduino supported boards](https://docs.arduino.cc/arduino-cloud/reference/supported-boards-capabilities/)
- One first upload over USB is required before OTA can be used — [Upload Over the Air](https://docs.arduino.cc/arduino-cloud/sketches-editor/upload-over-the-air/)
- CLI: `arduino-cloud-cli ota upload --device-id <id> --file <file.bin>`; fleet: `ota mass-upload --fqbn <FQBN> --device-tags key=value --file <file.bin>`; `ota status`. Auth is an API client ID + secret (`ARDUINO_CLOUD_CLIENT` / `ARDUINO_CLOUD_SECRET`) — [arduino-cloud-cli](https://github.com/arduino/arduino-cloud-cli), [Arduino Cloud CLI docs](https://docs.arduino.cc/arduino-cloud/getting-started/arduino-cloud-cli)
- OTA is not included on the Free tier — [Plans, limits and quotas](https://docs.arduino.cc/arduino-cloud/spaces-plans-account/plans-limits-quotas/)
- Maker: 1 user, 25 Things, OTA, about US$72/yr; Team: 50 users, 100 Things, 1-year data retention, US$1,000/yr — [Arduino Cloud plans](https://cloud.arduino.cc/plans/). Conflict: the store lists Maker at US$50/yr ([store](https://store-usa.arduino.cc/products/cloud-maker-plan-one-year)) and a 2025 blog says US$6.99/month ([blog](https://blog.arduino.cc/2025/05/27/get-3-months-of-arduino-cloud-free-with-your-uno-r4-wifi/))
- Team store listing includes API access at 10 requests/second — [Team plan](https://store-usa.arduino.cc/products/cloud-team-plan-one-year)
- A user forum report (about mid-2026) says API/CLI OTA to an Opta returned HTTP 500 and the legacy endpoint failed with every token type; no confirmed fix found — [Arduino Forum](https://forum.arduino.cc/t/title-ota-upload-broken-via-api-500-on-opta-both-api-key-and-user-token-legacy-endpoint-dead/1447310)

Arduino PLC IDE (Opta, no cloud)
- PLC IDE 1.1.0 (March 2026) added OTA over Modbus TCP on Ethernet, "even through VPNs", updating both PLC runtime and Arduino sketch — [Arduino blog](https://blog.arduino.cc/2026/03/03/new-plc-ide-version-1-1-0-brings-remote-lifecycle-management-to-opta/)
- PLC IDE is Windows-only and closed source — [Hackster](https://www.hackster.io/news/arduino-brings-modbus-tcp-over-the-air-updates-to-the-arduino-plc-ide-1-1-0-f5b2c6539b22)

ESPHome
- CLI: `esphome run <yaml> --device <IP>` compiles and uploads OTA; `esphome upload --file firmware.bin --device <IP>`; OTA password can come from `ESPHOME_OTA_PASSWORD` — [ESPHome CLI](https://esphome.io/guides/cli/)
- ESPHome is self-run tooling (CLI/dashboard); no per-device fee appears in its docs — [ESPHome CLI](https://esphome.io/guides/cli/)

balena (Linux containers)
- `balena push` builds and releases; `balena fleet pin <fleet> <commit>`, `balena device pin <uuid> <commit>`, draft releases only reach pinned devices — [balena CLI](https://docs.balena.io/reference/balena-cli/latest), [release policy](https://docs.balena.io/learn/deploy/release-strategy/release-policy)
- Delta updates (only binary differences downloaded) default on balenaOS >= 2.47.1 — [balena docs](https://docs.balena.io/learn/more/masterclasses/fleet-management)
- Pricing (US$): Free up to 10 devices; Prototype $159/mo (30 devices); Pilot $329/mo (60); Production $1,439/mo (110); extra devices about $2-3/mo. Lower annual-billing figures and an older structure also circulate, so confirm — [balena pricing](https://www.balena.io/pricing), [usagepricing](https://www.usagepricing.com/blueprint/balena)

Revolution Pi / any Linux box over Tailscale
- Tailscale (from April 2026): Personal free (up to 6 users), Standard US$8/user/mo, Premium US$18/user/mo; 50 tagged (non-human) devices included, then about US$1 each/month — [Tailscale pricing](https://tailscale.com/pricing/), [pricing FAQ](https://tailscale.com/docs/reference/faq/pricing) (figures partly from third-party trackers, e.g. [SSD Nodes](https://www.ssdnodes.com/learn/tailscale-pricing-explained))
- Once on the tailnet a Linux device is reached by its Tailscale IP / MagicDNS name (so normal SSH/scp work) — [Tailscale on Pi guide](https://www.sunfounder.com/blogs/news/how-to-access-raspberry-pi-remotely-with-tailscale-no-port-forwarding)

Teltonika RMS (routers/gateways; remote path to a PLC behind them)
- 1 credit = 30 days of management for one device; API exists to read and buy credits — [RMS API](https://wiki.teltonika-networks.com/view/RMS_API), [API credits](https://wiki.teltonika-networks.com/view/RMS_API_Credits)
- Australian resellers: about A$5/device/month or A$50/device/year — [RFShop](https://rfshop.com.au/product/teltonika-rms-credits/), [Telco Antennas](https://www.telcoantennas.com.au/teltonika-rms-remote-management-system-25598)
- First 5 GB of Connect/VPN data free per company, then paid — [RMS packages](https://teltonika-networks.com/newsroom/managing-your-fleet-your-way-rms-packages-explained)

Shelly
- Gen2+ devices have RPC methods `Shelly.Update` (firmware by stage or URL) and `Script.PutCode` (upload script code in chunks) — [Shelly service](https://shelly-api-docs.shelly.cloud/gen2/ComponentsAndServices/Shelly), [Script](https://shelly-api-docs.shelly.cloud/gen2/ComponentsAndServices/Script)
- Cloud Premium about EUR 3.99/month or EUR 35.99/yr (page may be old) — [Shelly Premium](https://www.shelly.com/pages/shelly-app-premium)

PLC vendor remote services
- HMS Ewon Talk2M: free tier (1 concurrent VPN connection, traffic cap) — [brochure](https://media.hms-networks.com/image/upload/v1675178048/Documents/Brochures/Ewon_brochure_Talk2M_EN.pdf); Light about EUR 480 and Pro about EUR 900 (reseller, ex VAT) — [Foxon](https://eshop.foxon.eu/talk2m-ewon-cloud); Ewon Cosy+ router A$1,397.95 inc GST — [RS Australia](https://au.rs-online.com/web/p/routers/2502724)
- Siemens SINEMA Remote Connect is a licensed VPN server/client; engineering is then done in TIA Portal — [SINEMA RC manual](https://cache.industry.siemens.com/dl/files/712/109826712/att_1162812/v1/BA_SINEMA-RC-Server_76_en-US.pdf)
- Schneider documents connecting EcoStruxure Machine Expert to a PLC through a VPN — [Schneider FAQ](https://www.se.com/au/en/faqs/FA408694/)

### Inferences
- Scriptability ranking for an AI agent: Linux over VPN/SSH and ESPHome (plain CLI) and balena (CLI + API) > arduino-cloud-cli > Shelly local RPC > Teltonika RMS (mostly management/tunnel) > vendor PLC services (GUI engineering tools).
- For Opta specifically there are two different OTA paths: Arduino Cloud (scriptable, Arduino sketches, Opta WiFi only) and PLC IDE over Modbus TCP (IEC 61131 programs, Windows GUI, not obviously scriptable).
- Per-device costs at fleet scale: balena is the dearest (about US$5-13/device/month when a paid tier's monthly price is divided by its included devices; free up to 10); Teltonika about A$4-5; Arduino Team works out to about US$0.83/Thing/month if all 100 are used; Tailscale near zero for a small fleet.

### Gaps
- Whether the Arduino Cloud OTA API 500 error is fixed. Test before committing.
- Whether PLC IDE Modbus OTA can be run from a command line: no evidence either way.
- Whether Shelly's cloud API (as opposed to local RPC) can push firmware or scripts: not confirmed.
- KUNBUS/Revolution Pi official fleet or update service: nothing found.
- Siemens/Schneider/Rockwell per-site pricing and command-line download support: not established.

## 2. Rollback / fail-safe when an update bricks or misbehaves

### Takeaway
balenaOS and recent ESPHome on ESP32 have documented automatic rollback; for Opta and plain Linux no automatic application-level rollback was found, so plan on bench testing, staged rollout and someone able to visit. No platform's rollback protects against a program that boots fine but drives a pump wrongly.

### Cited Findings
- ESPHome 2026.1.0 added OTA rollback on ESP32 (ESP-IDF): bootloader reverts if the device crashes/resets before the boot is marked good; on by default; older bootloaders may need one serial flash — [ESPHome 2026.1.0](https://esphome.io/changelog/2026.1.0/)
- ESPHome safe mode: after repeated failed boots it starts with only serial, network and OTA — [safe_mode](https://esphome.io/components/safe_mode.html); can be triggered remotely via a switch — [safe mode switch](https://esphome.io/components/switch/safe_mode/)
- A user reported unexpected rollbacks with ESPHome 2026.4.0 (watchdog) — [GitHub discussion](https://github.com/emporia-vue-local/esphome/discussions/409)
- balenaOS host updates have two automatic rollbacks: `rollback-health` (boots but unhealthy) and `rollback-altboot` (cannot boot) — [balena rollbacks](https://docs.balena.io/reference/OS/updates/rollbacks). This covers the host OS; application rollback is by pinning an earlier release — [release policy](https://docs.balena.io/learn/deploy/release-strategy/release-policy)
- Opta: double-pressing reset enters bootloader mode for USB re-upload (physical access needed); a corrupted bootloader can leave no USB port — [Arduino Forum](https://forum.arduino.cc/t/corrupted-opta-bootloader/1338108)
- Opta OTA failures have been reported, with a community fix of updating the bootloader and formatting QSPI flash (physical access) — [Opta OTA update error](https://forum.arduino.cc/t/opta-ota-update-error/1267603); one user reported the board stayed offline after a failed OTA — [Forum](https://forum.arduino.cc/t/arduino-opta-ota-faults-and-cloud-dont-recognize-the-device-as-reconnected/1404840)
- Opta QSPI flash can become read-only; Arduino publishes a recovery article — [Arduino help](https://support.arduino.cc/hc/en-us/articles/16289852333212-Recover-an-Arduino-Opta-with-read-only-flash-memory)
- RevPi Connect models include hardware watchdogs (implementation varies by model) — [KUNBUS watchdog](https://revolutionpi.com/en/knowledge/watchdog)

### Inferences
- A watchdog only restarts a hung device; it does not restore the previous program.
- Controllers driving pumps/machines should fail to a safe output state on reboot, with hard-wired protections (e-stop, float/pressure switches, motor overloads) independent of anything that can be updated remotely.
- Practical release recipe: test on an identical bench unit, deploy to one site, wait, then the rest (balena pinning / Arduino device tags / per-device ESPHome upload make this possible); keep the previous binary ready.

### Gaps
- No official statement found on whether Opta's bootloader automatically reverts a bad OTA image. Treat as "no" until proven by deliberately pushing a broken build on the bench.
- No default A/B rollback for stock Revolution Pi images was found.

## 3. Security practices and risks of remotely updating equipment that controls pumps or machines

### Takeaway
The expected baseline is: no inbound open ports, outbound-initiated VPN or brokered access, MFA and individual accounts, access off unless needed, logging, a way to isolate, and no auto-restart of machinery. Internet-exposed PLCs were actively attacked in US water systems in 2026.

### Cited Findings
- US agencies (advisory AA26-097A, April 2026) reported attackers exploiting internet-exposed Rockwell PLCs in water, energy and government via vendor engineering software — [Tenable summary](https://www.tenable.com/blog/coordinated-cyberattack-on-minnesota-water-utilities-what-you-need-to-know), [FBI alert](https://www.fbi.gov/investigate/cyber/alerts/2026/malicious-cyber-actors-targeting-water-and-wastewater-sector-internet--facing-programmable-logic-controllers-causing-operational-disruptions)
- ESPHome now requires API encryption and SHA256 OTA authentication — [ESPHome 2026.1.0](https://esphome.io/changelog/2026.1.0/)
- Opta has an ATECC608B secure element — [Opta datasheet](https://docs.arduino.cc/resources/datasheets/AFX00001-AFX00002-AFX00003-datasheet.pdf). No documented authentication/encryption was found for the Modbus TCP OTA path — [Arduino blog](https://blog.arduino.cc/2026/03/03/new-plc-ide-version-1-1-0-brings-remote-lifecycle-management-to-opta/)
- AS/NZS 4024 (secondary summary): a machine should not restart automatically after a stop without a deliberate action, and after an e-stop release needs a separate start command — [TEG Risk](https://tegrisk.com.au/news/what-is-a-safety-reset-in-machine-safety-definition-standards-and-common-mistakes/)
- A vendor blog recommends version-controlling safety PLC code, restricting access and revalidating after changes, and says AS/NZS 4024.1503 was published June 2026 (unverified) — [Fast Automation](https://fast-automation.com/blog/post/machine-safety-as-nzs-4024-2026)
- An older AS 4024.1 (1996) flags remote access to programmable safety systems as a risk to assess — [AS 4024.1-1996 copy](https://www.parliament.wa.gov.au/publications/tabledpapers.nsf/displaypaper/3810451a714468e84db6e4bcc8257513002f6a9a/$file/tp+451.pdf) (superseded edition)

### Inferences
- Risks specific to pumps/machines: unexpected start on reboot; outputs dropping mid-cycle (dry running, overflow, loss of water/stock); nobody on site to see it; update interrupted on weak 4G; a leaked fleet API key giving control of every customer site at once.
- Controls: agree with each customer when updates may happen; confirm someone can isolate locally; give the site a physical "remote update enable" switch or local isolator; never put safety functions in the remotely updated program.
- A contractor doing this for customers is effectively the "third-party vendor" that the ACSC guidance addresses, so customers may expect these controls in writing.

### Gaps
- No Australian regulator guidance specifically on WHS duties for remote program changes was found. Electrical licensing/WHS obligations should be checked with the state regulator.
- SOCI Act obligations (for water/critical infrastructure customers) were not researched.

## 4. Official guidance (ACSC and partners)

### Takeaway
ASD's ACSC has directly relevant guidance: the January 2026 joint "Secure connectivity principles for OT", a remote-access-to-OT publication (2023) and an ICS remote access protocol (2021).

### Cited Findings
- Secure connectivity principles for OT (Jan 2026, UK NCSC with ASD ACSC and partners), eight principles: balance risks and opportunities; limit exposure; centralise and standardise connections; use standardised and secure protocols; harden the OT boundary; limit impact of compromise; log and monitor all connectivity; establish an isolation plan — [cyber.gov.au](https://www.cyber.gov.au/publication/secure-connectivity-principles-for-operational-technology), [NCSC](https://www.ncsc.gov.uk/collection/operational-technology/secure-connectivity/introduction)
- Connections should be initiated outbound from inside the OT environment to avoid exposed inbound ports; outside access brokered via a secure gateway; use just-in-time access (enabled only when required) — same sources
- They are design goals, not minimum compliance requirements — [NCSC](https://www.ncsc.gov.uk/collection/operational-technology/secure-connectivity/introduction)
- Remote access to OT environments (first published March 2023): at least two "jumps", separate credentials and MFA at each, idle jump sessions suspended after 15 minutes, a rapid disconnection plan, independent security assessment; patches brought in from within OT rather than over the remote session — [cyber.gov.au](https://www.cyber.gov.au/business-government/secure-design/operational-technology-environments/remote-access-to-operational-technology-environments)
- ICS remote access protocol: turn remote access off when not in use; physically disconnect or use a key switch; authorised staff member monitors each session; senior approval; MFA; remove connection after 30 minutes inactivity; credentials expire after 24 hours — [cyber.gov.au](https://www.cyber.gov.au/business-government/secure-design/operational-technology-environments/industrial-control-systems-remote-access-protocol)

### Inferences
- An always-on cloud OTA channel with a long-lived API key sits awkwardly against "off unless needed"; a key switch / enable input and short-lived or tightly held credentials narrow the gap. Much of this guidance is aimed at larger OT sites, so apply it in proportion.

### Gaps
- Full text of the pages could not be opened in this session; confirm wording before quoting to a customer.

## 5. Remote sites: 4G only or poor coverage in regional Australia

### Takeaway
3G is gone, so devices need 4G (or LTE-M/NB-IoT/satellite); favour outbound-initiated connections, small or delta updates, and tools that tolerate dropouts. Opta has no built-in cellular, so it needs an external router.

### Cited Findings
- 3G networks are shut down (Telstra and Optus by late 2024); 3G-only equipment dropped offline — [vocphone](https://vocphone.com/features/news/australia-3g-shutdown-aftermath-business-2026)
- Telstra Satellite Messaging (Starlink direct-to-cell) launched June 2025; extra satellite apps from July 2026; Telstra says it is not designed for real-time or high-speed use — [Telstra](https://www.telstra.com.au/exchange/telstra-to-bring-spacex-s-starlink-satellite-to-mobile-technolog), [ACS Information Age](https://ia.acs.org.au/article/2026/telstra-boosts-remote-connectivity-with-starlink-apps.html). IoT over direct-to-cell is described as a future plan.
- Opta WiFi connectivity is Wi-Fi and Ethernet — [supported boards](https://docs.arduino.cc/arduino-cloud/reference/supported-boards-capabilities/)
- balena delta updates reduce download size — [balena docs](https://docs.balena.io/learn/more/masterclasses/fleet-management)

### Inferences
- Typical architecture: 4G router (e.g. Teltonika) with external antenna at the cabinet, controller on Ethernet, outbound VPN/RMS. Carrier CGNAT usually blocks inbound connections on ordinary SIMs, so outbound-initiated VPN (Tailscale, RMS, Talk2M) or a static-IP/private-APN service is needed.
- No mobile coverage: a satellite internet terminal (e.g. Starlink) feeding the same router; direct-to-cell phone satellite services are not a substitute for device updates today.
- Full container images are a poor fit for marginal links unless delta updates are used; microcontroller binaries are small by comparison.

### Gaps
- No sourced data on Starlink business plan pricing, carrier CGNAT/static IP options, or LTE-M coverage for firmware updates. Per-site coverage must be checked on Telstra/Optus maps or with an on-site signal test.

## 6. Can Claude Code itself run these tools?

### Takeaway
Yes for anything with a CLI or HTTP API. From a laptop on the VPN it can reach devices directly; a cloud session is restricted by its network allowlist and proxy, so it suits cloud-service deploys (Arduino Cloud, balena) more than VPN/LAN ones.

### Cited Findings
- Cloud sessions run in an environment that sets network access, environment variables and setup script; default access is limited, and extra domains can be added — [cloud environments](https://code.claude.com/docs/en/cloud-environments)
- Network secrets let a session use an API key without the key entering the VM; environment variables are readable by anyone using the environment — [cloud environments](https://code.claude.com/docs/en/cloud-environments)
- Cloud session outbound traffic goes through a security proxy — [data usage](https://code.claude.com/docs/en/data-usage)
- Remote Control lets a session running on your own computer be continued from another device — [Remote Control](https://code.claude.com/docs/en/remote-control)
- Permission rules are evaluated deny, ask, allow; "ask" rules can force a prompt for specific commands; Bash pattern rules are not a security boundary; hooks are recommended for zero-exception rules — [permissions](https://code.claude.com/docs/en/permissions), [best practices](https://code.claude.com/docs/en/best-practices)

### Inferences
- Recommended setup: Claude Code on a company laptop (or a small always-on office machine) with the CLI tools and VPN; it writes code, compiles, tests on a bench unit; a human approves each production deploy (ask rule plus hook, and ideally deploy credentials that Claude cannot use unattended).
- A cloud session could call Arduino Cloud or balena if their API domains are allowed and keys are provided; joining a Tailscale network or reaching a device's LAN from a cloud session is doubtful and untested.
- Observed in this research session (a cloud session): several documentation hosts could not be fetched because they were outside the allowed domains, which illustrates that allowlisting is needed.

### Gaps
- No documentation found on Tailscale/VPN from Claude Code cloud sessions.
- Vendor GUI tools (PLC IDE, TIA Portal) were not shown to be drivable from the command line.
