package com.schoolproject.mailingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private androidx.appcompat.widget.Toolbar toolbar;
    private FloatingActionButton fabCompose;
    private ActionBarDrawerToggle drawerToggle;
    private TextView toolbarTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupToolbar();
        setupNavigationDrawer();
        setupFab();

        if (savedInstanceState == null) {
            loadFragment(new InboxFragment());
        }
    }

    private void initializeViews() {
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        toolbar = findViewById(R.id.toolbar);
        fabCompose = findViewById(R.id.fabCompose);
        toolbarTitle = findViewById(R.id.toolbar_title);
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setHomeButtonEnabled(true);
            actionBar.setDisplayShowTitleEnabled(false);
        }

        drawerToggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );
        drawerLayout.addDrawerListener(drawerToggle);
        drawerToggle.syncState();
    }

    private void setupNavigationDrawer() {
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                Fragment fragment = null;
                String title = "MailingApp";

                if (itemId == R.id.nav_inbox) {
                    fragment = new InboxFragment();
                    title = "Inbox";
                } else if (itemId == R.id.nav_unread) {
                    fragment = new UnreadFragment();
                    title = "Unread";
                } else if (itemId == R.id.nav_starred) {
                    fragment = new StarredFragment();
                    title = "Starred";
                } else if (itemId == R.id.nav_drafts) {
                    fragment = new DraftsFragment();
                    title = "Drafts";
                } else if (itemId == R.id.nav_sent) {
                    fragment = new SentFragment();
                    title = "Sent";
                } else if (itemId == R.id.nav_archive) {
                    fragment = new ArchiveFragment();
                    title = "Archive";
                } else if (itemId == R.id.nav_trash) {
                    fragment = new TrashFragment();
                    title = "Trash";
                } else if (itemId == R.id.nav_label_work) {
                    Toast.makeText(MainActivity.this, "Work Label - Coming Soon", Toast.LENGTH_SHORT).show();
                    title = "Work";
                } else if (itemId == R.id.nav_label_personal) {
                    Toast.makeText(MainActivity.this, "Personal Label - Coming Soon", Toast.LENGTH_SHORT).show();
                    title = "Personal";
                } else if (itemId == R.id.nav_label_important) {
                    Toast.makeText(MainActivity.this, "Important Label - Coming Soon", Toast.LENGTH_SHORT).show();
                    title = "Important";
                }

                if (fragment != null) {
                    loadFragment(fragment);
                }

                toolbarTitle.setText(title);
                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });
    }

    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.contentFrame, fragment);
        transaction.commit();
    }

    private void setupFab() {
        fabCompose.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, ComposeEmailActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_search) {
            loadFragment(new SearchFragment());
            toolbarTitle.setText("Search");
            return true;
        }
        if (drawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}