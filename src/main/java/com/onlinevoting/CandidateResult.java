package com.onlinevoting;

public record CandidateResult(int id, String name, long votes) {
    public String initials() {
        String[] parts = name.trim().split("\\s+");
        if (parts.length == 0 || parts[0].isBlank()) return "?";
        return parts.length == 1
                ? parts[0].substring(0, 1).toUpperCase()
                : (parts[0].substring(0, 1) + parts[parts.length - 1].substring(0, 1)).toUpperCase();
    }
}
