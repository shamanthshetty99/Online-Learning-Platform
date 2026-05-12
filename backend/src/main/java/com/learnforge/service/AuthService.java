package com.learnforge.service;

import com.learnforge.config.JwtUtil;
import com.learnforge.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Handles signup, login, and Google OAuth verification.
 * In-memory store — swap with UserRepository + MySQL for production.
 */
@Service
public class AuthService {

    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private JwtUtil jwtUtil;

    @Value("${app.google.client-id:}")
    private String googleClientId;

    private final List<User> store = new ArrayList<>();

    // ── Email Sign-Up ──────────────────────────────────────────────────
    public User signup(String name, String email, String password) throws Exception {
        boolean exists = store.stream()
            .anyMatch(u -> u.getEmail().equalsIgnoreCase(email));
        if (exists) throw new Exception("Email already registered");

        User u = new User();
        u.setId((long)(store.size() + 1));
        u.setName(name);
        u.setEmail(email);
        u.setPasswordHash(passwordEncoder.encode(password));
        u.setRole("STUDENT");
        u.setProvider("email");
        store.add(u);
        return u;
    }

    // ── Email Login ────────────────────────────────────────────────────
    public User login(String email, String password) throws Exception {
        User u = store.stream()
            .filter(x -> x.getEmail().equalsIgnoreCase(email))
            .findFirst()
            .orElseThrow(() -> new Exception("No account found with that email"));

        if (!passwordEncoder.matches(password, u.getPasswordHash()))
            throw new Exception("Incorrect password");

        return u;
    }

    // ── Google OAuth ───────────────────────────────────────────────────
    /**
     * Verifies a Google ID token returned by the frontend GSI library.
     * Requires the google-api-client dependency and a configured client ID.
     *
     * To enable:
     *   1. Add your Google Client ID to application.properties:
     *      app.google.client-id=YOUR_CLIENT_ID.apps.googleusercontent.com
     *   2. Uncomment the GoogleIdTokenVerifier code below.
     */
    public User verifyGoogleToken(String idToken) throws Exception {
        // ── Uncomment this block when google-api-client is on the classpath ──
        /*
        if (googleClientId == null || googleClientId.isBlank())
            throw new Exception("Google Client ID not configured");

        NetHttpTransport transport = new NetHttpTransport();
        JsonFactory jsonFactory = GsonFactory.getDefaultInstance();
        GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(transport, jsonFactory)
            .setAudience(Collections.singletonList(googleClientId))
            .build();

        GoogleIdToken gToken = verifier.verify(idToken);
        if (gToken == null) throw new Exception("Invalid Google ID token");

        GoogleIdToken.Payload payload = gToken.getPayload();
        String email    = payload.getEmail();
        String name     = (String) payload.get("name");
        String picture  = (String) payload.get("picture");
        String googleId = payload.getSubject();

        // Find existing user or create new one
        return store.stream()
            .filter(u -> u.getEmail().equalsIgnoreCase(email))
            .findFirst()
            .orElseGet(() -> {
                User newUser = new User();
                newUser.setId((long)(store.size() + 1));
                newUser.setName(name);
                newUser.setEmail(email);
                newUser.setProvider("google");
                newUser.setGoogleId(googleId);
                newUser.setRole("STUDENT");
                store.add(newUser);
                return newUser;
            });
        */

        // Placeholder until Google Client ID is configured
        throw new UnsupportedOperationException(
            "Set app.google.client-id in application.properties to enable Google Sign-In");
    }

    // ── Token Response Builder ─────────────────────────────────────────
    public Map<String, Object> buildTokenResponse(User user) {
        String token = jwtUtil.generate(user.getId(), user.getEmail(), user.getRole());
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("token",  token);
        res.put("userId", user.getId());
        res.put("name",   user.getName());
        res.put("email",  user.getEmail());
        res.put("role",   user.getRole());
        return res;
    }
}
