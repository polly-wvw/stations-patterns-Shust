package by.bch.stations;

import java.util.List;

/** Формат JSON: массив объектов с полями name, type, tracks. */
public class JsonFormat implements ReportFormat {
    @Override
    public String format(List<Station> stations) {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < stations.size(); i++) {
            Station s = stations.get(i);
            result.append("{")
                    .append("\"name\":\"").append(s.getName()).append("\",")
                    .append("\"type\":\"").append(s.getType()).append("\",")
                    .append("\"tracks\":").append(s.getTracks())
                    .append("}");
            if (i < stations.size() - 1) result.append(",");
        }
        return result.append("]").toString();
    }
}