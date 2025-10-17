-- *********************************************************************
-- Update Database Script
-- This script is to be executed in SQL Plus
-- It will set up:
--   1. FILE_SIZE as a new column for the table: 
--   2. ...
-- *********************************************************************
-- Change Log:
-- By Wendell Su
-- *********************************************************************
ALTER TABLE "PHAC_SMS"."CV_REQUEST_ATTACHMENTS"
  ADD FILE_SIZE NUMBER DEFAULT 0;