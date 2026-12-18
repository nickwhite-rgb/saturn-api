# Saturn Command Center: approved design mock-ups

**Approved by Nick on 24 Nov 2026.** This is the look to build the real app to.

Live version (with comments and tweaks): https://claude.ai/artifact/Fq6icUzQXM3vonxnjjwKN4

| File | Screen |
|---|---|
| `Clean-Overview.dc.html` | Light mode – Dashboard (the layout to use for both modes) |
| `Clean-IO.dc.html` | Light mode – Site I/O page with forcing |
| `Main.dc.html` | Dark mode – Dashboard (dark colours, glow, numbers style) |
| `ControlRoom-IO.dc.html` | Dark mode – Site I/O page |
| `Settings.dc.html` | Settings (gear button) |
| `Users.dc.html` | Users & permissions list (super admin only) |
| `UserAccess.dc.html` | One user's tick-and-flick access page |
| `Network.dc.html` | Radio network: shed hub, links, signal, 4G backup, LoRaWAN sensors (draft idea) |

| `SitePhone.dc.html` | Site page (phone), e.g. Dan Williams: map of the property, locations (Shed 1–4) with status, the boards in each shed, latest events, site contact/access notes |
| `Board.dc.html` | Board page (big screen), e.g. Dan Williams › Shed 4 › Board S4-1: drawing of the Arduino Opta with every wire running from its real terminal to a plain-English card (what it is, where it goes, live state), board layout with the door open, board facts, talk-to-change with Yes approval, roadmap, change history |
| `DevicePhone.dc.html` | Board page (phone) for the same board: device drawing, inputs/outputs list, chat, history, roadmap |

## What's decided

- One layout (light mode's) in **light and dark**, with a sun/moon toggle and a settings gear in the top bar of every screen.
- **Saturn logo top left:** the full logo on the dashboard, the planet mark on inner pages. Files and colours are in `/brand`.
- **Purple** for active tabs, buttons, ticks and the line under the top bar. **Silver** for lines and secondary text. **Navy** as the base. Montserrat for headings, Open Sans for text.
- Status colours keep their meaning: green = OK, orange = alarm, amber = forced.
- **Roles:** Super admin (Nick only for now) and User. New users start with no sites and no adjust rights. Each site has See and Adjust boxes, plus ability ticks: Add sites, Force I/O, Ask AI, Phone alerts.

These files are the design canvas's source; the logos inside them point at the copies uploaded to the live mock-up. Readings and names in them are sample data.


**Hierarchy:** Site → location (shed/building) → board/cabinet → device. Each board has its own page.

**Note:** the Opta drawing approximates the real unit's terminal layout. Check it against the actual device before using it as a wiring reference; the real app should also let you upload a photo of each board.
