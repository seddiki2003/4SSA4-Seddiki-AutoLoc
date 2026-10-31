package tn.esprit.tic.ssa.autoloc.controller;

/**
 * Constantes partagées par les contrôleurs (évite la duplication de littéraux).
 */
public final class ApiConstants {

    public static final String OK = "200";
    public static final String CREATED = "201";
    public static final String NO_CONTENT = "204";
    public static final String BAD_REQUEST = "400";
    public static final String NOT_FOUND = "404";
    public static final String CONFLICT = "409";

    public static final String ROOT = "";
    public static final String SLASH = "/";
    public static final String BY_ID = "/{id}";
    public static final String RETRIEVE_BY_ID = "/retrieve/{id}";
    public static final String REMOVE_BY_ID = "/remove/{id}";
    public static final String RETRIEVE_ALL = "/retrieve-all";
    public static final String ADD = "/add";
    public static final String UPDATE = "/update";

    public static final String ID_POSITIF = "L'identifiant doit être un entier positif";

    private ApiConstants() {
    }
}
