# Entidades da API Terraria

```mermaid
erDiagram
    BIOME ||--o{ NPC : "abriga"
    BIOME ||--o{ BOSS : "possui"
    BOSS ||--o{ ITEM : "pode deixar"

    BIOME {
        bigint id PK
        varchar name
        varchar description
    }
    NPC {
        bigint id PK
        varchar name
        varchar role
        bigint biome_id FK
    }
    BOSS {
        bigint id PK
        varchar name
        int health
        varchar difficulty
        bigint biome_id FK
    }
    ITEM {
        bigint id PK
        varchar name
        varchar category
        varchar rarity
        bigint boss_id FK
    }
```

`NPC` e `Boss` pertencem a um `Biome`. Um `Boss` pode estar associado a vários `Item`; um `Item` pode estar sem chefe associado. As tabelas são criadas pelo JPA quando a API conecta ao MySQL.
