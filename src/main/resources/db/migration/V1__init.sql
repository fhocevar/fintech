CREATE TABLE users (id UUID PRIMARY KEY, name VARCHAR(150) NOT NULL, document VARCHAR(40) NOT NULL UNIQUE, email VARCHAR(150) NOT NULL UNIQUE, password_hash VARCHAR(255) NOT NULL, created_at TIMESTAMP NOT NULL);
CREATE TABLE accounts (id UUID PRIMARY KEY, user_id UUID NOT NULL UNIQUE, balance NUMERIC(19,2) NOT NULL, created_at TIMESTAMP NOT NULL);
CREATE TABLE payments (id UUID PRIMARY KEY, payer_document VARCHAR(40) NOT NULL, receiver_document VARCHAR(40) NOT NULL, amount NUMERIC(19,2) NOT NULL, currency VARCHAR(3) NOT NULL, status VARCHAR(30) NOT NULL, created_at TIMESTAMP NOT NULL);
CREATE TABLE ledger_entries (id UUID PRIMARY KEY, transaction_id UUID NOT NULL, account_id UUID NOT NULL, type VARCHAR(20) NOT NULL, amount NUMERIC(19,2) NOT NULL, description VARCHAR(255), created_at TIMESTAMP NOT NULL);
CREATE INDEX idx_ledger_transaction_id ON ledger_entries(transaction_id);
CREATE INDEX idx_ledger_account_id ON ledger_entries(account_id);
