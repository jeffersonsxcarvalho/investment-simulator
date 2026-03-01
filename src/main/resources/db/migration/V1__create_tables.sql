CREATE TABLE produtos (
                          id INTEGER PRIMARY KEY AUTOINCREMENT,
                          nome TEXT NOT NULL,
                          tipoProduto TEXT NOT NULL,
                          rentabilidadeAnual REAL NOT NULL,
                          risco TEXT NOT NULL,
                          prazoMinMeses INTEGER,
                          prazoMaxMeses INTEGER,
                          valorMin REAL,
                          valorMax REAL
);

CREATE TABLE simulacoes (
                            id INTEGER PRIMARY KEY AUTOINCREMENT,
                            clienteId INTEGER,
                            produtoNome TEXT,
                            tipoProduto TEXT,
                            valorInvestido REAL,
                            prazoMeses INTEGER,
                            rentabilidadeAplicada REAL,
                            valorFinal REAL,
                            dataSimulacao TIMESTAMP
);