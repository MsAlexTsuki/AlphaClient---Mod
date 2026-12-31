package com.alpharip.staffmod.prototypes.assisttracker;

public final class AssistPlayerStats {
    private final String playerId;
    private final String playerName;
    private final int assists;
    private final double totalDamage;

    public AssistPlayerStats(String playerId, String playerName, int assists, double totalDamage) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.assists = assists;
        this.totalDamage = totalDamage;
    }

    public String getPlayerId() { return playerId; }
    public String getPlayerName() { return playerName; }
    public int getAssists() { return assists; }
    public double getTotalDamage() { return totalDamage; }
}
