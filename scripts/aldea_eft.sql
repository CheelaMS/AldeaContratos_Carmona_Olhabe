-- =====================================================================
--  MINECREFT · CONTRATOS DE LA ALDEA · EFT DSY1102 (Desarrollo Orientado a Objetos)
--  Script para MySQL 8 (Laragon) o MariaDB 10.4+ (XAMPP).
--  Ejecútalo COMPLETO en phpMyAdmin (pestaña SQL) o en HeidiSQL. No lo modifiques.
-- =====================================================================

-- 1) Base de datos del examen.
CREATE DATABASE IF NOT EXISTS aldea_eft CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE aldea_eft;

-- 2) Una sola tabla para los dos tipos de contrato.
--    La columna "tipo" indica qué subclase de Contrato se debe reconstruir.
CREATE TABLE IF NOT EXISTS contratos (
    id               INT AUTO_INCREMENT PRIMARY KEY,                -- Identificador generado por MySQL.
    codigo           VARCHAR(10)  NOT NULL,                          -- Ej: REC-001 / CON-001.
    descripcion      VARCHAR(60)  NOT NULL,                          -- Qué hay que hacer.
    tipo             ENUM('RECOLECCION','CONSTRUCCION') NOT NULL,    -- Subclase a reconstruir.
    unidades         INT          NOT NULL,                          -- Recursos o bloques (1..2304).
    recompensa_base  INT          NOT NULL,                          -- Esmeraldas base (1..64).
    completado       BOOLEAN      NOT NULL DEFAULT FALSE,            -- Pendiente (0) o completado (1).
    creado_en        TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_contratos_codigo UNIQUE (codigo),                  -- Código único.
    CONSTRAINT ck_contratos_unidades CHECK (unidades BETWEEN 1 AND 2304),
    CONSTRAINT ck_contratos_base     CHECK (recompensa_base BETWEEN 1 AND 64)
);

-- 3) Comprobación: la tabla parte vacía.
SELECT * FROM contratos;
