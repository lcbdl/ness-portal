# Local Oracle Setup

1. set up user and schema on local database

    1. docker ps
    2. docker exec -it a05f38602cee bash

    3. sqlplus system/SuperSecretPa55W0rd@FREE

        1. ALTER SESSION SET "_ORACLE_SCRIPT"=true;

        2. CREATE USER SDP_USER IDENTIFIED by sdp_user_123;
        3. ALTER USER SDP_USER quota unlimited on USERS;
        4. GRANT ALL PRIVILEGES TO SDP_USER;

        5. CREATE USER PHAC_SMS IDENTIFIED by phac_sms_123;
        6. ALTER USER PHAC_SMS quota unlimited on USERS;
        7. GRANT ALL PRIVILEGES TO PHAC_SMS;

        8. exit;

2. Export data from local database
    1. execute bash in oracle local db container
        1. docker ps
        2. docker exec -it b3b784e3efad bash
    2. create folder to save dump files
        1. mkdir dmp
        2. chown oracle dmp
    3. create directory in oracle
        1. sqlplus system/SuperSecretPa55W0rd@FREE
        2. create directory dmppath as '/home/oracle/dmp';
        3. grant exp_full_database to PHAC_SMS;
        4. exit sqlplus,
    4. run expdp PHAC_SMS/phac_sms_123 schemas=PHAC_SMS directory=dmppath dumpfile=data.dmp
    5. copy data.dmp to host server
        1. docker cp b3b784e3efad:/home/oracle/dmp/data.dmp .
        
3. Import data to local database
    1. execute bash in oracle local db container
        1. docker ps
        2. docker exec -it 9fff7e140080 bash
    2. create folder to save dump files in container
        1. mkdir dmp
        2. chown oracle:oinstall dmp
    3. copy data.dmp from host server
        1. Open another terminal on host
        2. docker cp data.dmp 9fff7e140080:/home/oracle/dmp/data.dmp
    4. chown in container
        1. back to the terminal in the container in step 3.b.
        2. su
        3. chown oracle:oinstall dmp/data.dmp
        4. chmod +r dmp/data.dmp
    5. create directory in oracle
        1. sqlplus system/SuperSecretPa55W0rd@FREE
        2. create directory dmppath as '/home/oracle/dmp';
        3. grant imp_full_database to PHAC_SMS;
        4. exit sqlplus,
    6. run impdp phac_sms/phac_sms_123 schemas=phac_sms directory=dmppath dumpfile=data.dmp
