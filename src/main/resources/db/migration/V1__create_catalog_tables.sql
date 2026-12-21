CREATE TABLE category
(
    id          bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name        varchar(100) NOT NULL,
    slug        varchar(120) NOT NULL UNIQUE,
    parent_id   bigint NULL REFERENCES category(id),
    description text NULL,
    created_at  timestamptz  NOT NULL,
    updated_at  timestamptz  NOT NULL,
    UNIQUE NULLS NOT DISTINCT (parent_id, name)
);

CREATE TABLE product
(
    id          bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    sku         varchar(50)    NOT NULL UNIQUE,
    name        varchar(200)   NOT NULL,
    description text NULL,
    brand       varchar(100) NULL,
    category_id bigint         NOT NULL REFERENCES category (id),
    price       numeric(12, 2) NOT NULL CHECK (price > 0),
    currency    char(3)        NOT NULL DEFAULT 'INR',
    status      varchar(20)    NOT NULL DEFAULT 'DRAFT' CHECK (status IN ('DRAFT', 'ACTIVE', 'ARCHIVED')),
    version     bigint         NOT NULL DEFAULT 0,
    created_at  timestamptz    NOT NULL,
    updated_at  timestamptz    NOT NULL
);

CREATE INDEX idx_product_category_id ON product (category_id);
CREATE INDEX idx_category_parent_id ON category (parent_id);