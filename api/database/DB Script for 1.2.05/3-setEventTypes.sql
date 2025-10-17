CREATE TABLE phac_sms.cv_event_types
(
  event_type_id        NUMBER,
  event_type_name_eng  VARCHAR2(100),
  event_type_name_frc  VARCHAR2(100),
  event_icon           BLOB,
  last_updated_by      VARCHAR2(100),
  last_update_date     DATE,
  created_by           VARCHAR2(100),
  creation_date        DATE,
  CONSTRAINT cv_event_types_pk PRIMARY KEY (event_type_id)
);


CREATE OR REPLACE PUBLIC SYNONYM cv_event_types FOR phac_sms.cv_event_types;

GRANT SELECT, UPDATE, INSERT, DELETE ON cv_event_types TO sdp_user;