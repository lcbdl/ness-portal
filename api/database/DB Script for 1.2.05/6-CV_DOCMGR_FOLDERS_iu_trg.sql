
create or replace trigger cv_docmgr_folders_iu_trg BEFORE
    INSERT OR UPDATE ON cv_docmgr_folders
    FOR EACH ROW
BEGIN
  IF INSERTING THEN
    IF :NEW.docmgr_folder_id IS NULL THEN
      :NEW.docmgr_folder_id  :=  hibernate_seq.NEXTVAL;
    END IF;
    :NEW.creation_date  :=  SYSDATE;
    :NEW.created_by     :=  NVL(V ('APP_USER'),'SYS');
  END IF;

  :NEW.last_update_date  :=  SYSDATE;
  :NEW.last_updated_by   :=  NVL(V ('APP_USER'),'SYS');
END cv_docmgr_folders_iu_trg;
