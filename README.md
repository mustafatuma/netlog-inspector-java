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
