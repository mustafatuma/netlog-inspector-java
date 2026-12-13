# netlog-inspector-java

Lightweight open-source Java CLI tool for parsing network logs, analyzing suspicious IP/port patterns, and generating security audit summaries.

## Features (v0.1)
- Scans plain-text network and authentication log files line by line
- Detects IPv4 addresses and counts event frequencies per host
- Flags failed authentication attempts (`FAILED`, `DENIED`, `401`)

## Quick Start
```bash
javac src/LogInspector.java
java -cp src LogInspector sample.log
```

## Roadmap
- [ ] Support CSV and JSON audit report exports
- [ ] Add port-scan threshold alerting
- [ ] Add CIDR subnet filtering
