package groupe13.esgi.gestionnaireEvenement.dto;

public record ReponseApi<T>(
        String msg,
        T donnees
) {
    public static <T> ReponseApi<T> de(String msg, T donnees) {
        return new ReponseApi<>(msg, donnees);
    }
}