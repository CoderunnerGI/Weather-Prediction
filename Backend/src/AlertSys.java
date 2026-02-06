import java.util.ArrayList;
import java.util.List;

public class AlertSystem {
    private List<String> alertHistory = new ArrayList<>();

    public String checkAlerts(double rainfall, double waterLevel, double prediction) {
        StringBuilder alert = new StringBuilder();

        // Critical Alerts
        if (waterLevel > 90 || prediction > 80) {
            alert.append("🚨 CRITICAL: Flood Imminent! Evacuation advised. ");
        }
        else if (waterLevel > 85 || prediction > 70) {
            alert.append("⚠️ HIGH ALERT: Possible overflow detected! ");
        }

        // Rainfall Alerts
        if (rainfall > 150) {
            alert.append("🌧️ EXTREME Rainfall: ").append(String.format("%.1f", rainfall)).append("mm ");
        } else if (rainfall > 100) {
            alert.append("🌧️ HEAVY Rainfall: ").append(String.format("%.1f", rainfall)).append("mm ");
        } else if (rainfall > 50) {
            alert.append("🌧️ MODERATE Rainfall: ").append(String.format("%.1f", rainfall)).append("mm ");
        }

        // Water Level Alerts
        if (waterLevel > 80) {
            alert.append("💧 HIGH Water Level: ").append(String.format("%.1f", waterLevel)).append("cm ");
        } else if (waterLevel > 60) {
            alert.append("💧 MEDIUM Water Level: ").append(String.format("%.1f", waterLevel)).append("cm ");
        }

        // Prediction-based Alerts
        if (prediction > 60) {
            alert.append("📈 High Flood Risk: ").append(String.format("%.1f", prediction)).append("% ");
        }

        String finalAlert = alert.length() > 0 ? alert.toString() : "✅ All Systems Normal";

        // Log alert to history
        alertHistory.add(String.format("[%s] %s",
                java.time.LocalDateTime.now().toString(), finalAlert));

        // Keep only last 50 alerts
        if (alertHistory.size() > 50) {
            alertHistory.remove(0);
        }

        return finalAlert;
    }

    public List<String> getAlertHistory() {
        return new ArrayList<>(alertHistory);
    }

    public String getAlertLevel(double rainfall, double waterLevel, double prediction) {
        if (waterLevel > 90 || prediction > 80 || rainfall > 180) return "CRITICAL";
        if (waterLevel > 80 || prediction > 60 || rainfall > 120) return "HIGH";
        if (waterLevel > 60 || prediction > 40 || rainfall > 80) return "MEDIUM";
        return "LOW";
    }
}