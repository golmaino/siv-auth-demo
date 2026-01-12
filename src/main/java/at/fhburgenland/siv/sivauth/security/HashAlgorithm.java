package at.fhburgenland.siv.sivauth.security;

public enum HashAlgorithm {
    BCRYPT,
    PBKDF2,
    ARGON2;

    public static HashAlgorithm fromHash(String hash) {
        if (hash == null) throw new IllegalArgumentException("Hash is null");

        if (hash.startsWith("$2a$") || hash.startsWith("$2b$") || hash.startsWith("$2y$")) {
            return BCRYPT;
        }
        if (hash.startsWith("{pbkdf2}") || hash.startsWith("$pbkdf2")) {
            return PBKDF2;
        }
        if (hash.startsWith("$argon2")) {
            return ARGON2;
        }

        throw new IllegalArgumentException("Unknown hash format");
    }
}
