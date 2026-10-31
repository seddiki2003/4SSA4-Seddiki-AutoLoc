package tn.esprit.tic.ssa.autoloc.dto;

/**
 * Expressions régulières et messages partagés par les DTO.
 */
public final class ValidationPatterns {

    public static final String TELEPHONE = "^\\+?\\d{8,15}$";
    public static final String TELEPHONE_MESSAGE =
            "Le téléphone doit contenir entre 8 et 15 chiffres (le préfixe + est autorisé)";

    public static final String IMMATRICULATION = "^[A-Za-z0-9 -]{4,20}$";
    public static final String IMMATRICULATION_MESSAGE =
            "L'immatriculation doit contenir 4 à 20 caractères (lettres, chiffres, espaces ou tirets)";

    public static final String NOM = "^[\\p{L} '-]*$";
    public static final String NOM_MESSAGE = "ne doit contenir que des lettres, espaces, apostrophes ou tirets";

    private ValidationPatterns() {
    }
}
