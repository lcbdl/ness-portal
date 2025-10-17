FROM mcr.microsoft.com/playwright:focal

# copy project (including tests)
COPY . /e2e

WORKDIR /e2e

RUN rm -rf .env.*

# Install dependencies
RUN npm install
# Install browsers
RUN npx playwright install

# Run playwright test
#CMD [ "npx", "playwright", "test", "--reporter=list" ]
#CMD [ "npx", "playwright", "test", "--project=chromium", "--reporter=junit"]
# Keep container running
CMD tail -f /dev/null

