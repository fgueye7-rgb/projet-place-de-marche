CREATE DATABASE IF NOT EXISTS place_marche;
USE place_marche;

CREATE TABLE IF NOT EXISTS utilisateurs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    mot_de_passe_hash VARCHAR(255) NOT NULL,
    telephone VARCHAR(30),
    role ENUM('CLIENT','VENDEUR','ADMIN') NOT NULL DEFAULT 'CLIENT'
);

CREATE TABLE IF NOT EXISTS boutiques (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    vendeur_id BIGINT NOT NULL,
    nom VARCHAR(150) NOT NULL,
    description TEXT,
    statut ENUM('EN_ATTENTE','VALIDEE','SUSPENDUE') DEFAULT 'EN_ATTENTE',
    FOREIGN KEY (vendeur_id) REFERENCES utilisateurs(id)
);

CREATE TABLE IF NOT EXISTS categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    parent_id BIGINT NULL,
    FOREIGN KEY (parent_id) REFERENCES categories(id)
);

CREATE TABLE IF NOT EXISTS produits (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(150) NOT NULL,
    description TEXT,
    marque VARCHAR(100),
    categorie_id BIGINT,
    FOREIGN KEY (categorie_id) REFERENCES categories(id),
    FULLTEXT(nom, description)
);

CREATE TABLE IF NOT EXISTS offres (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    produit_id BIGINT NOT NULL,
    boutique_id BIGINT NOT NULL,
    prix DECIMAL(12,2) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    etat ENUM('NEUF','OCCASION') DEFAULT 'NEUF',
    active BOOLEAN DEFAULT TRUE,
    FOREIGN KEY (produit_id) REFERENCES produits(id),
    FOREIGN KEY (boutique_id) REFERENCES boutiques(id)
);

CREATE TABLE IF NOT EXISTS commandes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    client_id BIGINT NOT NULL,
    date_commande DATETIME DEFAULT CURRENT_TIMESTAMP,
    statut ENUM('EN_ATTENTE','PAYEE','ANNULEE','EXPEDIEE','LIVREE') DEFAULT 'EN_ATTENTE',
    total DECIMAL(12,2) DEFAULT 0,
    FOREIGN KEY (client_id) REFERENCES utilisateurs(id)
);