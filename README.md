# netlog-inspector-java

Lightweight open-source Java CLI tool that scans network and authentication logs and summarizes activity per IPv4 address.

## Features (v0.2)
- Finds valid IPv4 addresses anywhere in a line
- Flags lines containing `failed`, `denied` (any case) or a standalone `401`
- Counts total and failed events per IP, most failures first

## Requirements
Java 11 or newer

## Quick Start
```bash
javac src/LogInspector.java
java -cp src LogInspector sample.log
```
## Port Rehberi
Verilen port numaralarının yaygın servis adlarını gösterir.

```bash
javac src/PortRehberi.java
java -cp src PortRehberi 22 25 3389 9999
```

```text
22 -> SSH
25 -> SMTP
3389 -> RDP
9999 -> Bilinmiyor
```
## Limitations
Source and destination addresses are not distinguished.

## Roadmap
- [ ] Unit tests
- [ ] Failed-attempt threshold alerting (`--threshold`)
- [ ] CSV and JSON report exports
- [ ] Port-scan detection
- [ ] CIDR subnet filtering

## License
See [LICENSE](LICENSE).
