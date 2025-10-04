package com.example.cartshare.features.group.presentation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.cartshare.R
import com.example.cartshare.core.Resource
import com.example.cartshare.features.auth.domain.model.User
import com.example.cartshare.core.presentation.components.BackTopBar
import com.example.cartshare.core.presentation.components.text.TextHeadlineMedium
import com.example.cartshare.core.presentation.components.text.TextHeadlineSmall
import com.example.cartshare.core.presentation.components.text.TextSubtitleMedium
import com.example.cartshare.core.presentation.components.text.TextTitleLarge
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun GroupSettingsScreen(
    navController: NavController,
    groupId: String,
    viewModel: GroupSettingsViewModel = koinViewModel(parameters = { parametersOf(groupId) }),
) {
    val uiState by viewModel.uiState.collectAsState()
    val groupResource = uiState.groupResource
    val inviteUserResource = uiState.inviteUserResource

    Scaffold(
        topBar = {
            BackTopBar(
                title = "Group Settings",
                onBackClick = { navController.popBackStack() },
            )
        },
    ) { pv ->
        when (groupResource) {
            is Resource.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(groupResource.message ?: "Something went wrong.")
                }
            }
            is Resource.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is Resource.Success -> {
                val group = groupResource.data
                Column(
                    modifier =
                        Modifier
                            .padding(pv)
                            .verticalScroll(rememberScrollState())
                            .fillMaxSize(),
                ) {
                    TextHeadlineMedium(text = group.name)
                    TextSubtitleMedium(text = "created on // TODO")
                    TextSubtitleMedium(text = "${group.members.size} members")
                    TextTitleLarge(text = "Group Invitation Code")
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TextHeadlineSmall(text = "#AH45F7")
                        IconButton(onClick = {
                            // TODO: Implement copy to clipboard functionality
                        }) {
                            Icon(Icons.Filled.ContentCopy, null)
                        }
                    }
                    TextTitleLarge(text = "Members")
                    AddMemberRow(onClick = {
                        viewModel.onShowInviteUserDialog()
                    })
                    for (member in group.members.sortedWith(
                        compareByDescending<User> {
                            it.id == group.owner.id
                        }.thenBy { it.firstName },
                    )) {
                        GroupMemberRow(member, isOwner = member == group.owner, onClick = { memberId ->
                            // TODO navigate to profile screen
                        })
                    }
                    TextTitleLarge("History")
                }
            }
        }
        InviteUserDialog(
            isVisible = uiState.showInviteUserDialog,
            value = uiState.inviteUserEmail,
            inviteUserResource = inviteUserResource,
            onValueChange = { viewModel.onInviteUserEmailChange(it) },
            onInviteClick = { viewModel.onInviteUserClick() },
            onDismiss = { viewModel.onDismissInviteUserDialog() },
        )
    }
}

@Composable
private fun GroupMemberRow(
    member: User,
    isOwner: Boolean,
    onClick: (memberId: String) -> Unit,
) {
    val text2 = if (isOwner) "Owner" else "Member"
    ImageAndTextRow(
        R.drawable.ic_launcher_background,
        "${member.firstName} ${member.lastName}",
        text2,
        onClick = {
            onClick(member.id)
        },
    )
}

@Composable
private fun AddMemberRow(onClick: () -> Unit) {
    ImageAndTextRow(
        R.drawable.ic_launcher_background,
        "Add User",
        onClick = {
            onClick()
        },
    )
}

@Composable
private fun ImageAndTextRow(
    @DrawableRes res: Int,
    text1: String,
    text2: String = "",
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier =
            modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(5.dp))
                .clickable { onClick() }
                .padding(8.dp),
    ) {
        Image(
            painterResource(res),
            contentDescription = null,
            modifier =
                Modifier
                    .size(40.dp)
                    .clip(CircleShape),
        )
        Column(verticalArrangement = Arrangement.Center) {
            Text(
                text = text1,
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
            )
            if (text2.isNotEmpty()) {
                Text(text = text2, fontStyle = FontStyle.Italic)
            }
        }
    }
}
