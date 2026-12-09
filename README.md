# Timing Side-Channel Attack – PIN-Prüfung in Java

Dieses Beispiel entstand im Modul Hardware-Sicherheit im Studiengang IT-Sicherheit an der BHT Berlin.

## Problem

Die ursprüngliche Methode beendet den Vergleich sofort, wenn die PIN-Längen unterschiedlich sind oder eine falsche Ziffer erkannt wird. Dadurch können zeitliche Unterschiede Informationen über die richtige PIN preisgeben.

## Meine Lösung

In der verbesserten Methode wird der Längenunterschied mithilfe von XOR in das Ergebnis aufgenommen. Die Schleife durchläuft alle Zeichen der richtigen PIN, ohne beim ersten Unterschied abzubrechen. Die Unterschiede werden mit bitweisen XOR- und OR-Operationen gesammelt.

Dadurch wird der vom übereinstimmenden Präfix abhängige vorzeitige Abbruch vermieden. Eine vollständig konstante Laufzeit ist jedoch nicht garantiert, insbesondere bei unterschiedlichen PIN-Längen und durch Optimierungen der JVM.

## Dateien

- `VulnerablePinCheck.java`: ursprüngliche Methode aus der Aufgabenstellung
- `ImprovedPinCheck.java`: meine verbesserte Methode

**Autor:** Mohammed Talawi
