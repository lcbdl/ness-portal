
create or replace trigger cv_calendar_events_iu_trg BEFORE
    INSERT OR UPDATE ON cv_calendar_events
    FOR EACH ROW
BEGIN
  IF INSERTING THEN
    IF :NEW.calendar_event_id IS NULL THEN
      :NEW.calendar_event_id  :=  CV_CALENDAR_EVENTS_SEQ.NEXTVAL;
    END IF;
    :NEW.creation_date  :=  SYSDATE;
    :NEW.created_by     :=  NVL(V ('APP_USER'),'SYS');
  END IF;

  :NEW.last_update_date  :=  SYSDATE;
  :NEW.last_updated_by   :=  NVL(V ('APP_USER'),'SYS');
END cv_calendar_events_iu_trg;