public class PepperedPasswordEncoder implements PasswordEncoder {

    private final BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();
    private final byte[] pepper;

    public PepperedPasswordEncoder(String pepper) {
        // TODO: store the pepper as bytes (UTF-8)
    }

    @Override
    public String encode(CharSequence rawPassword) {
        // TODO: pepper the password, then let bcrypt hash it
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        // TODO: pepper the password the same way, then let bcrypt compare
    }

    private String applyPepper(CharSequence rawPassword) {
        // TODO: HMAC-SHA256(pepper, password), returned as a Base64 string
    }
}