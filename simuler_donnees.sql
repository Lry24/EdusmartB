-- Effacer les données existantes pour repartir à zéro (Ordre respectant les contraintes)
DELETE FROM notification;
DELETE FROM tentative_quiz;
DELETE FROM question;
DELETE FROM quiz;
DELETE FROM tache;
DELETE FROM message;
DELETE FROM note;
DELETE FROM cours;
DELETE FROM matiere;
DELETE FROM utilisateur;

-- 1. Insertion des Utilisateurs (2 Profs, 5 Elèves, 1 Admin)
INSERT INTO utilisateur (uid_firebase, prenom, nom, email, role, date_creation) VALUES
('eKqHIEy4Vyd4TeahrZ2mcDfDq203', 'Admin', 'EduSmart', 'admin@edusmart.com', 'ADMIN', NOW()),
('kOu8kqxsyZbzY9wE8wKD182X1TW2', 'Jean', 'Dupont', 'j.dupont@edusmart.com', 'ENSEIGNANT', NOW()),
('fK9RadcC8TQ6ag3Q0Hnm51eXK7s2', 'Marie', 'Curie', 'm.curie@edusmart.com', 'ENSEIGNANT', NOW()),
('gyU33i4gtueeG1prn27MhuRDG6v1', 'Lucas', 'Martin', 'lucas.martin@gmail.com', 'ETUDIANT', NOW()),
('GGR9oZTozAdruIESE190XonVeAw2', 'Emma', 'Bernard', 'emma.bernard@gmail.com', 'ETUDIANT', NOW()),
('72h57N4Q4mUmzSZXDyxv5dGARr22', 'Noah', 'Petit', 'noah.petit@gmail.com', 'ETUDIANT', NOW()),
('0WWpzFBphwd3Jai6oyqpPQFxsCH2', 'Jade', 'Roux', 'jade.roux@gmail.com', 'ETUDIANT', NOW()),
('CQVexPgd7gQOhY5mY6enivhfIgy1', 'Léo', 'Moreau', 'leo.moreau@gmail.com', 'ETUDIANT', NOW());

-- 2. Insertion des Matières
-- Jean Dupont enseigne les Maths et l'Info
-- Marie Curie enseigne la Physique
INSERT INTO matiere (nom, description, code_couleur, enseignant_id) VALUES
('Mathématiques', 'Calcul matriciel et analyse', '#4B49AC', (SELECT id FROM utilisateur WHERE uid_firebase = 'kOu8kqxsyZbzY9wE8wKD182X1TW2')),
('Informatique', 'Algorithmique et Java Spring Boot', '#5E5CE6', (SELECT id FROM utilisateur WHERE uid_firebase = 'kOu8kqxsyZbzY9wE8wKD182X1TW2')),
('Physique-Chimie', 'Thermodynamique et Optique', '#F5A623', (SELECT id FROM utilisateur WHERE uid_firebase = 'fK9RadcC8TQ6ag3Q0Hnm51eXK7s2'));

-- 3. Insertion des Cours
INSERT INTO cours (titre, description, matiere_id, url_pdf, url_video, telechargeable, date_creation) VALUES
('Algèbres Linéaire', 'Introduction aux espaces vectoriels', (SELECT id FROM matiere WHERE nom = 'Mathématiques'), 'linear_algebra.pdf', 'video_maths_1.mp4', true, NOW()),
('Spring Boot 101', 'Créer une API REST avec Spring', (SELECT id FROM matiere WHERE nom = 'Informatique'), 'springboot_intro.pdf', 'video_info_1.mp4', true, NOW()),
('Optique Géométrique', 'Lois de Snell-Descartes', (SELECT id FROM matiere WHERE nom = 'Physique-Chimie'), 'optique.pdf', 'video_physics_1.mp4', false, NOW());

-- 4. Insertion des Quiz
INSERT INTO quiz (titre, cours_id, duree_limite, points_total) VALUES
('Quiz Spring Boot Backend', (SELECT id FROM cours WHERE titre = 'Spring Boot 101'), 20, 100),
('Test Matrices', (SELECT id FROM cours WHERE titre = 'Algèbres Linéaire'), 15, 20);

-- 5. Insertion des Questions de Quiz
INSERT INTO question (quiz_id, intitule, options_json, reponse_correcte, points) VALUES
((SELECT id FROM quiz WHERE titre = 'Quiz Spring Boot Backend'), 'Quelle annotation démarre une app Spring Boot ?', '["@SpringBootApplication", "@Component", "@Controller", "@Service"]', '@SpringBootApplication', 50),
((SELECT id FROM quiz WHERE titre = 'Quiz Spring Boot Backend'), 'Lombok sert à quoi ?', '["Générer du code", "Sécurité", "Base de données", "UI"]', 'Générer du code', 50);

-- 6. Insertion des Notes (Simulation de 5 élèves)
INSERT INTO note (etudiant_id, matiere_id, valeur, type, date_evaluation) VALUES
((SELECT id FROM utilisateur WHERE uid_firebase = 'gyU33i4gtueeG1prn27MhuRDG6v1'), (SELECT id FROM matiere WHERE nom = 'Mathématiques'), 15.5, 'EXAMEN', NOW()),
((SELECT id FROM utilisateur WHERE uid_firebase = 'gyU33i4gtueeG1prn27MhuRDG6v1'), (SELECT id FROM matiere WHERE nom = 'Informatique'), 18.0, 'TEST', NOW()),
((SELECT id FROM utilisateur WHERE uid_firebase = 'GGR9oZTozAdruIESE190XonVeAw2'), (SELECT id FROM matiere WHERE nom = 'Mathématiques'), 12.0, 'EXAMEN', NOW()),
((SELECT id FROM utilisateur WHERE uid_firebase = 'GGR9oZTozAdruIESE190XonVeAw2'), (SELECT id FROM matiere WHERE nom = 'Physique-Chimie'), 14.5, 'DEVOIR', NOW()),
((SELECT id FROM utilisateur WHERE uid_firebase = '72h57N4Q4mUmzSZXDyxv5dGARr22'), (SELECT id FROM matiere WHERE nom = 'Informatique'), 10.0, 'TEST', NOW()),
((SELECT id FROM utilisateur WHERE uid_firebase = '0WWpzFBphwd3Jai6oyqpPQFxsCH2'), (SELECT id FROM matiere WHERE nom = 'Physique-Chimie'), 16.0, 'EXAMEN', NOW()),
((SELECT id FROM utilisateur WHERE uid_firebase = 'CQVexPgd7gQOhY5mY6enivhfIgy1'), (SELECT id FROM matiere WHERE nom = 'Mathématiques'), 09.0, 'TEST', NOW());

-- 7. Insertion de Messages (Simulation d'interaction Prof/Eleve)
INSERT INTO message (expediteur_id, destinataire_id, contenu, date_envoi, lu) VALUES
((SELECT id FROM utilisateur WHERE uid_firebase = 'kOu8kqxsyZbzY9wE8wKD182X1TW2'), (SELECT id FROM utilisateur WHERE uid_firebase = 'gyU33i4gtueeG1prn27MhuRDG6v1'), 'Bravo Lucas pour ton 18 en Info !', NOW(), false),
((SELECT id FROM utilisateur WHERE uid_firebase = 'GGR9oZTozAdruIESE190XonVeAw2'), (SELECT id FROM utilisateur WHERE uid_firebase = 'fK9RadcC8TQ6ag3Q0Hnm51eXK7s2'), 'Madame, je ne comprends pas le chapitre sur l''optique.', NOW(), true);

-- 8. Insertion des Tâches (Planning)
INSERT INTO tache (titre, description, date_echeance, priorite, matiere_id, etudiant_id, terminee) VALUES
('Réviser Spring', 'Revoir les annotations', NOW() + interval '1 day', 'ELEVE', (SELECT id FROM matiere WHERE nom = 'Informatique'), (SELECT id FROM utilisateur WHERE uid_firebase = 'gyU33i4gtueeG1prn27MhuRDG6v1'), false),
('DM de Maths', 'Exercices 1 à 5', NOW() + interval '2 days', 'MOYEN', (SELECT id FROM matiere WHERE nom = 'Mathématiques'), (SELECT id FROM utilisateur WHERE uid_firebase = 'gyU33i4gtueeG1prn27MhuRDG6v1'), false);

-- 9. Notifications
INSERT INTO notification (utilisateur_id, titre, message, type, lue) VALUES
((SELECT id FROM utilisateur WHERE uid_firebase = 'gyU33i4gtueeG1prn27MhuRDG6v1'), 'Nouveau Cours', 'Le cours sur Spring Boot est disponible.', 'INFORMATION', false);
